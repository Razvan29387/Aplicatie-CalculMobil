package com.example;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.Nullable;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CryptoUpdateService extends Service {
    private static final String TAG = "CryptoUpdateService";

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "Service started");
        fetchCryptoData();
        return START_STICKY;
    }

    private void fetchCryptoData() {
        CryptoApiService apiService = RetrofitClient.getClient().create(CryptoApiService.class);
        Call<List<Crypto>> call = apiService.getCryptoMarkets("usd", "market_cap_desc", 50, 1, false);

        call.enqueue(new Callback<List<Crypto>>() {
            @Override
            public void onResponse(Call<List<Crypto>> call, Response<List<Crypto>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    saveCryptoDataInBackground(response.body());
                }
            }

            @Override
            public void onFailure(Call<List<Crypto>> call, Throwable t) {
                Log.e(TAG, "Failed to fetch crypto data: " + t.getMessage());
            }
        });
    }

    private void saveCryptoDataInBackground(List<Crypto> data) {
        new Thread(() -> {
            DatabaseHelper db = new DatabaseHelper(getApplicationContext());
            db.clearCryptos();
            for (Crypto crypto : data) {
                db.insertCrypto(crypto);
            }
            Log.d(TAG, "Crypto data saved to database");
        }).start();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}