package com.example;

import com.google.gson.annotations.SerializedName;

public class CryptoDetail {
    @SerializedName("id")
    private String id;

    @SerializedName("symbol")
    private String symbol;

    @SerializedName("name")
    private String name;

    @SerializedName("description")
    private Description description;

    @SerializedName("image")
    private ImageData image;

    @SerializedName("market_data")
    private MarketData marketData;

    public static class Description {
        @SerializedName("en")
        private String english;

        public String getEnglish() { return english; }
        public void setEnglish(String english) { this.english = english; }
    }

    public static class ImageData {
        @SerializedName("large")
        private String large;

        public String getLarge() { return large; }
        public void setLarge(String large) { this.large = large; }
    }

    public static class MarketData {
        @SerializedName("current_price")
        private PriceData currentPrice;

        @SerializedName("market_cap")
        private MarketCapData marketCap;

        @SerializedName("total_volume")
        private VolumeData totalVolume;

        @SerializedName("high_24h")
        private HighData high24h;

        @SerializedName("low_24h")
        private LowData low24h;

        @SerializedName("price_change_percentage_24h")
        private double priceChangePercentage24h;

        public static class PriceData {
            @SerializedName("usd")
            private double usd;

            public double getUsd() { return usd; }
            public void setUsd(double usd) { this.usd = usd; }
        }

        public static class MarketCapData {
            @SerializedName("usd")
            private long usd;

            public long getUsd() { return usd; }
            public void setUsd(long usd) { this.usd = usd; }
        }

        public static class VolumeData {
            @SerializedName("usd")
            private long usd;

            public long getUsd() { return usd; }
            public void setUsd(long usd) { this.usd = usd; }
        }

        public static class HighData {
            @SerializedName("usd")
            private double usd;

            public double getUsd() { return usd; }
            public void setUsd(double usd) { this.usd = usd; }
        }

        public static class LowData {
            @SerializedName("usd")
            private double usd;

            public double getUsd() { return usd; }
            public void setUsd(double usd) { this.usd = usd; }
        }

        public PriceData getCurrentPrice() { return currentPrice; }
        public void setCurrentPrice(PriceData currentPrice) { this.currentPrice = currentPrice; }

        public MarketCapData getMarketCap() { return marketCap; }
        public void setMarketCap(MarketCapData marketCap) { this.marketCap = marketCap; }

        public VolumeData getTotalVolume() { return totalVolume; }
        public void setTotalVolume(VolumeData totalVolume) { this.totalVolume = totalVolume; }

        public HighData getHigh24h() { return high24h; }
        public void setHigh24h(HighData high24h) { this.high24h = high24h; }

        public LowData getLow24h() { return low24h; }
        public void setLow24h(LowData low24h) { this.low24h = low24h; }

        public double getPriceChangePercentage24h() { return priceChangePercentage24h; }
        public void setPriceChangePercentage24h(double priceChangePercentage24h) {
            this.priceChangePercentage24h = priceChangePercentage24h;
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Description getDescription() { return description; }
    public void setDescription(Description description) { this.description = description; }

    public ImageData getImage() { return image; }
    public void setImage(ImageData image) { this.image = image; }

    public MarketData getMarketData() { return marketData; }
    public void setMarketData(MarketData marketData) { this.marketData = marketData; }
}