package com.example;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.DecimalFormat;
import java.util.List;

public class WalletAdapter extends RecyclerView.Adapter<WalletAdapter.ViewHolder> {
    private List<Crypto> items;
    private Context context;
    private OnWalletItemClickListener listener;
    private DecimalFormat priceFormat = new DecimalFormat("#,##0.00");

    public interface OnWalletItemClickListener {
        void onRemoveClick(Crypto item);
    }

    public WalletAdapter(List<Crypto> items, Context context,
                            OnWalletItemClickListener listener) {
        this.items = items;
        this.context = context;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_wallet, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Crypto item = items.get(position);

        holder.tvName.setText(item.getName());
        holder.tvSymbol.setText(item.getSymbol().toUpperCase());
        holder.tvPrice.setText("$" + priceFormat.format(item.getCurrentPrice()));

        holder.btnRemove.setOnClickListener(v -> listener.onRemoveClick(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvSymbol, tvPrice;
        ImageButton btnRemove;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvPortfolioName);
            tvSymbol = itemView.findViewById(R.id.tvPortfolioSymbol);
            tvPrice = itemView.findViewById(R.id.tvPortfolioPrice);
            btnRemove = itemView.findViewById(R.id.btnRemoveFromPortfolio);
        }
    }
}
