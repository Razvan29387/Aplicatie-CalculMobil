package com.example;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.R;

import java.text.DecimalFormat;

public class CryptoDetailActivity extends AppCompatActivity { // PASUL 1: Am eliminat "implements SensorEventListener"
    private TextView tvName, tvSymbol, tvPrice, tvChange, tvHigh, tvLow;
    private TextView tvMarketCap, tvVolume, tvSupply, tvAth, tvAtl;
    private ImageView ivIcon;
    private Crypto crypto;

    private DecimalFormat priceFormat = new DecimalFormat("#,##0.00");
    private DecimalFormat largeFormat = new DecimalFormat("#,###");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crypto_detail);

        crypto = getIntent().getParcelableExtra("crypto");
        if (crypto == null) {
            finish();
            return;
        }

        initViews();
        displayCryptoDetails();
        // PASUL 3: Am eliminat apelul setupSensor();
    }

    private void initViews() {
        ivIcon = findViewById(R.id.ivCryptoIcon);
        tvName = findViewById(R.id.tvCryptoName);
        tvSymbol = findViewById(R.id.tvCryptoSymbol);
        tvPrice = findViewById(R.id.tvCurrentPrice);
        tvChange = findViewById(R.id.tvPriceChange);
        tvHigh = findViewById(R.id.tvHigh24h);
        tvLow = findViewById(R.id.tvLow24h);
        tvMarketCap = findViewById(R.id.tvMarketCap);
        tvVolume = findViewById(R.id.tvVolume);
        tvSupply = findViewById(R.id.tvSupply);
        tvAth = findViewById(R.id.tvAth);
        tvAtl = findViewById(R.id.tvAtl);
    }

    private void displayCryptoDetails() {
        tvName.setText(crypto.getName());
        tvSymbol.setText(crypto.getSymbol().toUpperCase());
        tvPrice.setText("$" + priceFormat.format(crypto.getCurrentPrice()));

        double changePercent = crypto.getPriceChangePercentage24h();
        String changeText = (changePercent >= 0 ? "+" : "") +
                priceFormat.format(changePercent) + "%";
        tvChange.setText(changeText);
        tvChange.setTextColor(changePercent >= 0 ?
                getResources().getColor(android.R.color.holo_green_dark) :
                getResources().getColor(android.R.color.holo_red_dark));

        tvHigh.setText("$" + priceFormat.format(crypto.getHigh24h()));
        tvLow.setText("$" + priceFormat.format(crypto.getLow24h()));
        tvMarketCap.setText("$" + largeFormat.format(crypto.getMarketCap()));
        tvVolume.setText("$" + largeFormat.format(crypto.getTotalVolume()));
        tvSupply.setText(largeFormat.format(crypto.getCirculatingSupply()) + " " +
                crypto.getSymbol().toUpperCase());
        tvAth.setText("$" + priceFormat.format(crypto.getAth()));
        tvAtl.setText("$" + priceFormat.format(crypto.getAtl()));

        Glide.with(this)
                .load(crypto.getImage())
                .placeholder(R.drawable.ic_crypto_placeholder)
                .into(ivIcon);
    }

    // PASUL 4 & 5: Am eliminat complet metodele setupSensor(), onSensorChanged(),
    // onAccuracyChanged(), refreshData(), onResume() și onPause().
}
