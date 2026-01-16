package com.example;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.R;

import java.text.DecimalFormat;
import java.util.List;

public class CryptoAdapter extends RecyclerView.Adapter<CryptoAdapter.CryptoViewHolder> {
    private List<Crypto> cryptoList;
    private Context context;
    private OnCryptoClickListener listener;
    private DecimalFormat priceFormat = new DecimalFormat("#,##0.00");
    private DecimalFormat percentFormat = new DecimalFormat("0.00");

    public interface OnCryptoClickListener {
        void onCryptoClick(Crypto crypto);
        void onAddToPortfolio(Crypto crypto);
    }

    public CryptoAdapter(List<Crypto> cryptoList, Context context, OnCryptoClickListener listener) {
        this.cryptoList = cryptoList;
        this.context = context;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CryptoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_crypto, parent, false);
        return new CryptoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CryptoViewHolder holder, int position) {
        Crypto crypto = cryptoList.get(position);

        holder.tvName.setText(crypto.getName());
        holder.tvSymbol.setText(crypto.getSymbol().toUpperCase());
        holder.tvPrice.setText("$" + priceFormat.format(crypto.getCurrentPrice()));

        double changePercent = crypto.getPriceChangePercentage24h();
        String changeText = (changePercent >= 0 ? "+" : "") + percentFormat.format(changePercent) + "%";
        holder.tvChange.setText(changeText);
        holder.tvChange.setTextColor(changePercent >= 0 ?
                context.getResources().getColor(android.R.color.holo_green_dark) :
                context.getResources().getColor(android.R.color.holo_red_dark));

        holder.tvRank.setText("#" + crypto.getMarketCapRank());

        // Load image with Glide
        Glide.with(context)
                .load(crypto.getImage())
                .placeholder(R.drawable.ic_crypto_placeholder)
                .into(holder.ivIcon);

        holder.itemView.setOnClickListener(v -> listener.onCryptoClick(crypto));
        holder.btnAdd.setOnClickListener(v -> listener.onAddToPortfolio(crypto));
    }

    @Override
    public int getItemCount() {
        return cryptoList.size();
    }

    static class CryptoViewHolder extends RecyclerView.ViewHolder {
        ImageView ivIcon;
        TextView tvName, tvSymbol, tvPrice, tvChange, tvRank;
        ImageButton btnAdd;

        public CryptoViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIcon = itemView.findViewById(R.id.ivCryptoIcon);
            tvName = itemView.findViewById(R.id.tvCryptoName);
            tvSymbol = itemView.findViewById(R.id.tvCryptoSymbol);
            tvPrice = itemView.findViewById(R.id.tvCryptoPrice);
            tvChange = itemView.findViewById(R.id.tvPriceChange);
            tvRank = itemView.findViewById(R.id.tvRank);
            btnAdd = itemView.findViewById(R.id.btnAddToPortfolio);
        }
    }
}