package com.example;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.example.Crypto;
import com.example.CryptoAdapter;
import com.example.CryptoApiService;
import com.example.CryptoDetailActivity;
import com.example.DatabaseHelper;
import com.example.LoginActivity;
import com.example.RetrofitClient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private CryptoAdapter adapter;
    private List<Crypto> cryptoList;
    private ProgressBar progressBar;
    private SwipeRefreshLayout swipeRefresh;

    private ExecutorService executorService;
    private Handler mainHandler;

    private Thread autoRefreshThread;
    private volatile boolean isRunning = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (!isUserLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        executorService = Executors.newFixedThreadPool(3);
        mainHandler = new Handler(Looper.getMainLooper());

        initViews();
        setupRecyclerView();
        loadCryptoData();
        startAutoRefreshThread();
    }

    private boolean isUserLoggedIn() {
        android.content.SharedPreferences prefs = getSharedPreferences("CryptoPrefs", MODE_PRIVATE);
        return prefs.getBoolean("is_logged_in", false);
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);
        swipeRefresh = findViewById(R.id.swipeRefresh);

        swipeRefresh.setOnRefreshListener(this::loadCryptoData);
    }

    private void setupRecyclerView() {
        cryptoList = new ArrayList<>();
        adapter = new CryptoAdapter(cryptoList, this, new CryptoAdapter.OnCryptoClickListener() {
            @Override
            public void onCryptoClick(Crypto crypto) {
                Intent intent = new Intent(MainActivity.this, CryptoDetailActivity.class);
                intent.putExtra("crypto", crypto);
                startActivity(intent);
            }

            @Override
            public void onAddToPortfolio(Crypto crypto) {
                addToPortfolioInBackground(crypto);
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void loadCryptoData() {
        progressBar.setVisibility(View.VISIBLE);

        CryptoApiService apiService = RetrofitClient.getClient().create(CryptoApiService.class);
        Call<List<Crypto>> call = apiService.getCryptoMarkets("usd", "market_cap_desc", 50, 1, false);

        call.enqueue(new Callback<List<Crypto>>() {
            @Override
            public void onResponse(Call<List<Crypto>> call, Response<List<Crypto>> response) {
                progressBar.setVisibility(View.GONE);
                swipeRefresh.setRefreshing(false);

                if (response.isSuccessful() && response.body() != null) {
                    cryptoList.clear();
                    cryptoList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    showToast("Failed to load data");
                }
            }

            @Override
            public void onFailure(Call<List<Crypto>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                swipeRefresh.setRefreshing(false);
                showToast("Error: " + t.getMessage());
            }
        });
    }

    private void addToPortfolioInBackground(Crypto crypto) {
        executorService.execute(() -> {
            DatabaseHelper db = new DatabaseHelper(this);
            long result = db.insertCrypto(crypto);

            mainHandler.post(() -> {
                if (result != -1) {
                    showToast(crypto.getName() + " added to wallet");
                } else {
                    showToast("Failed to add to wallet");
                }
            });
        });
    }

    private void startAutoRefreshThread() {
        autoRefreshThread = new Thread(() -> {
            while (isRunning) {
                try {
                    Thread.sleep(60000);

                    if (isRunning) {
                        mainHandler.post(() -> {
                            showToast("Auto-refreshing data...");
                            loadCryptoData();
                        });
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
            }
        });
        autoRefreshThread.start();
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_wallet) {
            startActivity(new Intent(this, WalletActivity.class));
            return true;
        } else if (id == R.id.action_refresh) {
            loadCryptoData();
            return true;
        } else if (id == R.id.action_database) {
            loadFromDatabase();
            return true;
        } else if (id == R.id.action_logout) {
            logoutUser();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void logoutUser() {
        isRunning = false;

        android.content.SharedPreferences prefs = getSharedPreferences("CryptoPrefs", MODE_PRIVATE);
        prefs.edit()
                .putBoolean("is_logged_in", false)
                .remove("current_user_email")
                .remove("login_time")
                .apply();

        showToast("Logged out successfully");

        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void loadFromDatabase() {
        progressBar.setVisibility(View.VISIBLE);

        executorService.execute(() -> {
            DatabaseHelper db = new DatabaseHelper(this);
            List<Crypto> dbData = db.getAllCryptos();

            mainHandler.post(() -> {
                progressBar.setVisibility(View.GONE);
                if (!dbData.isEmpty()) {
                    cryptoList.clear();
                    cryptoList.addAll(dbData);
                    adapter.notifyDataSetChanged();
                    showToast("Loaded " + dbData.size() + " items from database");
                } else {
                    showToast("No data in database");
                }
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        isRunning = false;
        if (autoRefreshThread != null) {
            autoRefreshThread.interrupt();
        }

        if (executorService != null && !executorService.isShutdown()) {
            executorService.shutdown();
        }
    }
}
