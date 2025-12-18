package com.example.electricitybillapp;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class BillAdapter extends RecyclerView.Adapter<BillAdapter.ViewHolder> {

    Context context;
    Cursor cursor;
    DBHelper dbHelper;

    public BillAdapter(Context context, Cursor cursor, DBHelper dbHelper) {
        this.context = context;
        this.cursor = cursor;
        this.dbHelper = dbHelper;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvMonth, tvFinal;
        Button btnDelete;

        public ViewHolder(View view) {
            super(view);
            tvMonth = view.findViewById(R.id.tvMonth);
            tvFinal = view.findViewById(R.id.tvFinal);
            btnDelete = view.findViewById(R.id.btnDelete);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.bill_list_item, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        if (!cursor.moveToPosition(position)) return;

        String month = cursor.getString(cursor.getColumnIndex(DBHelper.COL_MONTH));
        double finalCost = cursor.getDouble(cursor.getColumnIndex(DBHelper.COL_FINAL));
        int id = cursor.getInt(cursor.getColumnIndex(DBHelper.COL_ID));

        holder.tvMonth.setText(month);
        holder.tvFinal.setText(String.format("RM %.2f", finalCost));

        holder.btnDelete.setOnClickListener(v -> {
            dbHelper.deleteBill(id);
            cursor = dbHelper.getAllBills();
            notifyDataSetChanged();
        });
    }

    @Override
    public int getItemCount() {
        return (cursor == null) ? 0 : cursor.getCount();
    }
}
