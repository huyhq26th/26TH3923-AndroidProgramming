package com.example.baith8_recyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TinhThanhAdapter extends RecyclerView.Adapter<TinhThanhAdapter.TinhThanhViewHolder> {

    private Context context;
    private ArrayList<TinhThanh> dsTinhThanh;

    public TinhThanhAdapter(Context context, ArrayList<TinhThanh> dsTinhThanh) {
        this.context = context;
        this.dsTinhThanh = dsTinhThanh;
    }

    @NonNull
    @Override
    public TinhThanhViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.item_tinh_thanh, parent, false);
        return new TinhThanhViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TinhThanhViewHolder holder, int position) {
        TinhThanh tinh = dsTinhThanh.get(position);
        holder.tvTenTinh.setText(tinh.getTenTinh());
        holder.tvMoTa.setText(tinh.getMoTa());
        holder.imgTinh.setImageResource(tinh.getHinhAnh());

        // Bắt sự kiện khi bấm chọn từng thẻ
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, "Ban chon: " + tinh.getTenTinh(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return dsTinhThanh.size();
    }

    public static class TinhThanhViewHolder extends RecyclerView.ViewHolder {
        ImageView imgTinh;
        TextView tvTenTinh, tvMoTa;

        public TinhThanhViewHolder(@NonNull View itemView) {
            super(itemView);
            imgTinh = itemView.findViewById(R.id.imgTinh);
            tvTenTinh = itemView.findViewById(R.id.tvTenTinh);
            tvMoTa = itemView.findViewById(R.id.tvMoTa);
        }
    }
}