package com.example;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.R;

import java.text.DecimalFormat;

public class CryptoDetailActivity extends AppCompatActivity implements SensorEventListener {
    private TextView tvName, tvSymbol, tvPrice, tvChange, tvHigh, tvLow;
    private TextView tvMarketCap, tvVolume, tvSupply, tvAth, tvAtl;
    private ImageView ivIcon;
    private Crypto crypto;

    private SensorManager sensorManager;
    private Sensor accelerometer;
    private long lastUpdate = 0;
    private float lastX, lastY, lastZ;
    private static final int SHAKE_THRESHOLD = 800;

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
        setupSensor();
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

    private void setupSensor() {
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        if (sensorManager != null) {
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            if (accelerometer != null) {
                sensorManager.registerListener(this, accelerometer,
                        SensorManager.SENSOR_DELAY_NORMAL);
            }
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            long curTime = System.currentTimeMillis();

            if ((curTime - lastUpdate) > 100) {
                long diffTime = (curTime - lastUpdate);
                lastUpdate = curTime;

                float x = event.values[0];
                float y = event.values[1];
                float z = event.values[2];

                float speed = Math.abs(x + y + z - lastX - lastY - lastZ) / diffTime * 10000;

                if (speed > SHAKE_THRESHOLD) {
                    refreshData();
                }

                lastX = x;
                lastY = y;
                lastZ = z;
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Not needed
    }

    private void refreshData() {
        Toast.makeText(this, "Refreshing " + crypto.getName() + " data...",
                Toast.LENGTH_SHORT).show();
        // Here you would normally refresh the data from API
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (accelerometer != null) {
            sensorManager.registerListener(this, accelerometer,
                    SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }
}