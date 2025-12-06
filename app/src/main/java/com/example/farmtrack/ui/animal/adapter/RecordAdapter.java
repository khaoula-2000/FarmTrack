package com.example.farmtrack.ui.animal.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.farmtrack.R;
import com.example.farmtrack.data.model.HealthRecord;

import java.util.ArrayList;

public class RecordAdapter extends RecyclerView.Adapter<RecordAdapter.RecordViewHolder> {

    private Context context;
    private ArrayList<HealthRecord> list;
    private OnRecordClickListener listener;

    public interface OnRecordClickListener {
        void onRecordClick(HealthRecord record);
    }

    public RecordAdapter(Context context, ArrayList<HealthRecord> list, OnRecordClickListener listener) {
        this.context = context;
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RecordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.activity_item_record, parent, false);
        return new RecordViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull RecordViewHolder holder, int position) {
        HealthRecord r = list.get(position);

        holder.tvTitle.setText(r.getTitle());
        holder.tvDate.setText(r.getDate());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onRecordClick(r);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class RecordViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDate;

        public RecordViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvRecordTitle);
            tvDate = itemView.findViewById(R.id.tvRecordDate);
        }
    }
}
