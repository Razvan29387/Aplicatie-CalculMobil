package com.example;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class WalletActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private WalletAdapter adapter;
    private List<Crypto> walletItems;
    private ProgressBar progressBar;
    private TextView tvTotalValue, tvEmptyState;
    private DatabaseHelper db;
    private DecimalFormat priceFormat = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallet);

        db = new DatabaseHelper(this);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("My Wallet");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initViews();
        setupRecyclerView();
        loadWallet();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerViewPortfolio);
        progressBar = findViewById(R.id.progressBar);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvEmptyState = findViewById(R.id.tvEmptyState);
    }

    private void setupRecyclerView() {
        walletItems = new ArrayList<>();
        adapter = new WalletAdapter(walletItems, this,
                item -> removeFromWallet(item));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void loadWallet() {
        progressBar.setVisibility(View.VISIBLE);
        tvEmptyState.setVisibility(View.GONE);

        walletItems.clear();
        walletItems.addAll(db.getAllCryptos());

        if (walletItems.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            double totalValue = 0;
            for (Crypto item : walletItems) {
                totalValue += item.getCurrentPrice();
            }
            tvTotalValue.setText("Total Value: $" + priceFormat.format(totalValue));
        }

        adapter.notifyDataSetChanged();
        progressBar.setVisibility(View.GONE);
    }

    private void removeFromWallet(Crypto item) {
        int result = db.deleteCrypto(item.getId());
        if (result > 0) {
            Toast.makeText(this, item.getName() + " removed from wallet",
                    Toast.LENGTH_SHORT).show();
            loadWallet();
        } else {
            Toast.makeText(this, "Failed to remove: " + item.getName(),
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
