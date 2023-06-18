package com.codespear.wisequotes;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class QuotesAdapter extends RecyclerView.Adapter<QuotesAdapter.ViewHolder> {
    private final Context context;
    private final List<Quote> quotesList;
    public QuotesAdapter(Context context, List<Quote> list) {
        this.context = context;
        this.quotesList = list;
    }


    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quotes, parent, false);
        return new ViewHolder(view);
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        final Quote quote = this.quotesList.get(position);
        holder.textQuote.setText( quote.getQuote());
        holder.textAuthor.setText(quote.getAuthor());

        holder.copy.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("text copied", quote.getQuote());
            clipboard.setPrimaryClip(clip);

            Toast.makeText(context, "Text Copied", Toast.LENGTH_SHORT).show();
        });
        holder.share.setOnClickListener(v -> {
            Intent sendIntent = new Intent();
            sendIntent.setAction(Intent.ACTION_SEND);
            sendIntent.putExtra(Intent.EXTRA_TEXT, quote.getQuote());
            sendIntent.setType("text/plain");

            Intent shareIntent = Intent.createChooser(sendIntent, null);
            context.startActivity(shareIntent);
        });

    }

    public int getItemCount() {
        return this.quotesList.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView textQuote;
        private final TextView textAuthor;
        private final ImageView copy;
        private final ImageView share;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.textQuote = itemView.findViewById(R.id.quotes_text);
            this.textAuthor = itemView.findViewById(R.id.quotes_author);
            this.copy = itemView.findViewById(R.id.quotes_copy);
            this.share = itemView.findViewById(R.id.quotes_share);
        }
    }
}
