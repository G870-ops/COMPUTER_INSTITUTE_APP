package com.example.goutamcomputer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

@SuppressWarnings("ALL")
public class NoticesAdapter extends RecyclerView.Adapter<NoticesAdapter.NoticeViewHolder> {

    private List<String> notices;

    public NoticesAdapter(List<String> notices) {
        this.notices = notices;
    }

    @NonNull
    @Override
    public NoticeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_notice, parent, false);
        return new NoticeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoticeViewHolder holder, int position) {
        holder.tvNotice.setText(notices.get(position));
    }

    @Override
    public int getItemCount() {
        return notices.size();
    }

    static class NoticeViewHolder extends RecyclerView.ViewHolder {
        TextView tvNotice;

        public NoticeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNotice = itemView.findViewById(R.id.tvNotice);
        }
    }
}
