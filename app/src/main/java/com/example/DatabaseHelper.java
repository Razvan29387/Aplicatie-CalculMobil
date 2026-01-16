package com.example;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "CryptoTracker.db";
    private static final int DATABASE_VERSION = 1;

    // Crypto table
    private static final String TABLE_CRYPTO = "cryptos";
    private static final String COL_ID = "id";
    private static final String COL_SYMBOL = "symbol";
    private static final String COL_NAME = "name";
    private static final String COL_IMAGE = "image";
    private static final String COL_CURRENT_PRICE = "current_price";
    private static final String COL_MARKET_CAP = "market_cap";
    private static final String COL_MARKET_CAP_RANK = "market_cap_rank";
    private static final String COL_TOTAL_VOLUME = "total_volume";
    private static final String COL_HIGH_24H = "high_24h";
    private static final String COL_LOW_24H = "low_24h";
    private static final String COL_PRICE_CHANGE_24H = "price_change_24h";
    private static final String COL_PRICE_CHANGE_PERCENTAGE_24H = "price_change_percentage_24h";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_CRYPTO + " (" +
                COL_ID + " TEXT PRIMARY KEY, " +
                COL_SYMBOL + " TEXT, " +
                COL_NAME + " TEXT, " +
                COL_IMAGE + " TEXT, " +
                COL_CURRENT_PRICE + " REAL, " +
                COL_MARKET_CAP + " INTEGER, " +
                COL_MARKET_CAP_RANK + " INTEGER, " +
                COL_TOTAL_VOLUME + " INTEGER, " +
                COL_HIGH_24H + " REAL, " +
                COL_LOW_24H + " REAL, " +
                COL_PRICE_CHANGE_24H + " REAL, " +
                COL_PRICE_CHANGE_PERCENTAGE_24H + " REAL)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CRYPTO);
        onCreate(db);
    }

    public long insertCrypto(Crypto crypto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_ID, crypto.getId());
        values.put(COL_SYMBOL, crypto.getSymbol());
        values.put(COL_NAME, crypto.getName());
        values.put(COL_IMAGE, crypto.getImage());
        values.put(COL_CURRENT_PRICE, crypto.getCurrentPrice());
        values.put(COL_MARKET_CAP, crypto.getMarketCap());
        values.put(COL_MARKET_CAP_RANK, crypto.getMarketCapRank());
        values.put(COL_TOTAL_VOLUME, crypto.getTotalVolume());
        values.put(COL_HIGH_24H, crypto.getHigh24h());
        values.put(COL_LOW_24H, crypto.getLow24h());
        values.put(COL_PRICE_CHANGE_24H, crypto.getPriceChange24h());
        values.put(COL_PRICE_CHANGE_PERCENTAGE_24H, crypto.getPriceChangePercentage24h());

        long result = db.insertWithOnConflict(TABLE_CRYPTO, null, values,
                SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
        return result;
    }

    public int updateCrypto(Crypto crypto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_CURRENT_PRICE, crypto.getCurrentPrice());
        values.put(COL_MARKET_CAP, crypto.getMarketCap());
        values.put(COL_TOTAL_VOLUME, crypto.getTotalVolume());
        values.put(COL_HIGH_24H, crypto.getHigh24h());
        values.put(COL_LOW_24H, crypto.getLow24h());
        values.put(COL_PRICE_CHANGE_24H, crypto.getPriceChange24h());
        values.put(COL_PRICE_CHANGE_PERCENTAGE_24H, crypto.getPriceChangePercentage24h());

        int result = db.update(TABLE_CRYPTO, values, COL_ID + " = ?",
                new String[]{crypto.getId()});
        db.close();
        return result;
    }

    public List<Crypto> getAllCryptos() {
        List<Crypto> cryptoList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_CRYPTO, null, null, null, null, null,
                COL_MARKET_CAP_RANK + " ASC");

        if (cursor.moveToFirst()) {
            do {
                Crypto crypto = new Crypto();
                crypto.setId(cursor.getString(cursor.getColumnIndexOrThrow(COL_ID)));
                crypto.setSymbol(cursor.getString(cursor.getColumnIndexOrThrow(COL_SYMBOL)));
                crypto.setName(cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)));
                crypto.setImage(cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE)));
                crypto.setCurrentPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_CURRENT_PRICE)));
                crypto.setMarketCap(cursor.getLong(cursor.getColumnIndexOrThrow(COL_MARKET_CAP)));
                crypto.setMarketCapRank(cursor.getInt(cursor.getColumnIndexOrThrow(COL_MARKET_CAP_RANK)));
                crypto.setTotalVolume(cursor.getLong(cursor.getColumnIndexOrThrow(COL_TOTAL_VOLUME)));
                crypto.setHigh24h(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_HIGH_24H)));
                crypto.setLow24h(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_LOW_24H)));
                crypto.setPriceChange24h(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE_CHANGE_24H)));
                crypto.setPriceChangePercentage24h(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE_CHANGE_PERCENTAGE_24H)));

                cryptoList.add(crypto);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return cryptoList;
    }

    public Crypto getCryptoById(String id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_CRYPTO, null, COL_ID + " = ?",
                new String[]{id}, null, null, null);

        Crypto crypto = null;
        if (cursor != null && cursor.moveToFirst()) {
            crypto = new Crypto();
            crypto.setId(cursor.getString(cursor.getColumnIndexOrThrow(COL_ID)));
            crypto.setSymbol(cursor.getString(cursor.getColumnIndexOrThrow(COL_SYMBOL)));
            crypto.setName(cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)));
            crypto.setImage(cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE)));
            crypto.setCurrentPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_CURRENT_PRICE)));
            crypto.setMarketCap(cursor.getLong(cursor.getColumnIndexOrThrow(COL_MARKET_CAP)));
            crypto.setMarketCapRank(cursor.getInt(cursor.getColumnIndexOrThrow(COL_MARKET_CAP_RANK)));
            crypto.setTotalVolume(cursor.getLong(cursor.getColumnIndexOrThrow(COL_TOTAL_VOLUME)));
            crypto.setHigh24h(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_HIGH_24H)));
            crypto.setLow24h(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_LOW_24H)));
            crypto.setPriceChange24h(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE_CHANGE_24H)));
            crypto.setPriceChangePercentage24h(cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE_CHANGE_PERCENTAGE_24H)));
            cursor.close();
        }

        db.close();
        return crypto;
    }

    public void clearCryptos() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_CRYPTO, null, null);
        db.close();
    }

    public int deleteCrypto(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_CRYPTO, COL_ID + " = ?", new String[]{id});
        db.close();
        return result;
    }

    public boolean addToPortfolio(Crypto crypto) {
        return insertCrypto(crypto) != -1;
    }
}
