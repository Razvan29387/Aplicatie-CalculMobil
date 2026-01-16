package com.example;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

public class Crypto implements Parcelable {
    @SerializedName("id")
    private String id;

    @SerializedName("symbol")
    private String symbol;

    @SerializedName("name")
    private String name;

    @SerializedName("image")
    private String image;

    @SerializedName("current_price")
    private double currentPrice;

    @SerializedName("market_cap")
    private long marketCap;

    @SerializedName("market_cap_rank")
    private int marketCapRank;

    @SerializedName("total_volume")
    private long totalVolume;

    @SerializedName("high_24h")
    private double high24h;

    @SerializedName("low_24h")
    private double low24h;

    @SerializedName("price_change_24h")
    private double priceChange24h;

    @SerializedName("price_change_percentage_24h")
    private double priceChangePercentage24h;

    @SerializedName("circulating_supply")
    private double circulatingSupply;

    @SerializedName("total_supply")
    private double totalSupply;

    @SerializedName("ath")
    private double ath;

    @SerializedName("atl")
    private double atl;

    public Crypto() {}

    protected Crypto(Parcel in) {
        id = in.readString();
        symbol = in.readString();
        name = in.readString();
        image = in.readString();
        currentPrice = in.readDouble();
        marketCap = in.readLong();
        marketCapRank = in.readInt();
        totalVolume = in.readLong();
        high24h = in.readDouble();
        low24h = in.readDouble();
        priceChange24h = in.readDouble();
        priceChangePercentage24h = in.readDouble();
        circulatingSupply = in.readDouble();
        totalSupply = in.readDouble();
        ath = in.readDouble();
        atl = in.readDouble();
    }

    public static final Creator<Crypto> CREATOR = new Creator<Crypto>() {
        @Override
        public Crypto createFromParcel(Parcel in) {
            return new Crypto(in);
        }

        @Override
        public Crypto[] newArray(int size) {
            return new Crypto[size];
        }
    };

    // Getters
    public String getId() { return id; }
    public String getSymbol() { return symbol; }
    public String getName() { return name; }
    public String getImage() { return image; }
    public double getCurrentPrice() { return currentPrice; }
    public long getMarketCap() { return marketCap; }
    public int getMarketCapRank() { return marketCapRank; }
    public long getTotalVolume() { return totalVolume; }
    public double getHigh24h() { return high24h; }
    public double getLow24h() { return low24h; }
    public double getPriceChange24h() { return priceChange24h; }
    public double getPriceChangePercentage24h() { return priceChangePercentage24h; }
    public double getCirculatingSupply() { return circulatingSupply; }
    public double getTotalSupply() { return totalSupply; }
    public double getAth() { return ath; }
    public double getAtl() { return atl; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setSymbol(String symbol) { this.symbol = symbol; }
    public void setName(String name) { this.name = name; }
    public void setImage(String image) { this.image = image; }
    public void setCurrentPrice(double currentPrice) { this.currentPrice = currentPrice; }
    public void setMarketCap(long marketCap) { this.marketCap = marketCap; }
    public void setMarketCapRank(int marketCapRank) { this.marketCapRank = marketCapRank; }
    public void setTotalVolume(long totalVolume) { this.totalVolume = totalVolume; }
    public void setHigh24h(double high24h) { this.high24h = high24h; }
    public void setLow24h(double low24h) { this.low24h = low24h; }
    public void setPriceChange24h(double priceChange24h) { this.priceChange24h = priceChange24h; }
    public void setPriceChangePercentage24h(double priceChangePercentage24h) {
        this.priceChangePercentage24h = priceChangePercentage24h;
    }
    public void setCirculatingSupply(double circulatingSupply) {
        this.circulatingSupply = circulatingSupply;
    }
    public void setTotalSupply(double totalSupply) { this.totalSupply = totalSupply; }
    public void setAth(double ath) { this.ath = ath; }
    public void setAtl(double atl) { this.atl = atl; }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(id);
        dest.writeString(symbol);
        dest.writeString(name);
        dest.writeString(image);
        dest.writeDouble(currentPrice);
        dest.writeLong(marketCap);
        dest.writeInt(marketCapRank);
        dest.writeLong(totalVolume);
        dest.writeDouble(high24h);
        dest.writeDouble(low24h);
        dest.writeDouble(priceChange24h);
        dest.writeDouble(priceChangePercentage24h);
        dest.writeDouble(circulatingSupply);
        dest.writeDouble(totalSupply);
        dest.writeDouble(ath);
        dest.writeDouble(atl);
    }
}
