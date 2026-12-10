package com.example.baith8_recyclerview;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerViewDS;
    ArrayList<TinhThanh> dsTinhThanh;
    TinhThanhAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Ánh xạ RecyclerView
        recyclerViewDS = findViewById(R.id.recyclerViewDS);

        // 2. Nạp dữ liệu kèm hình ảnh từ thư mục res/drawable
        dsTinhThanh = new ArrayList<>();
        dsTinhThanh.add(new TinhThanh("Thanh Hoa", "Vung Bac Trung Bo", R.drawable.thanh_hoa));
        dsTinhThanh.add(new TinhThanh("Ha Noi", "Thu do Viet Nam", R.drawable.ha_noi));
        dsTinhThanh.add(new TinhThanh("Khanh Hoa", "Thanh pho bien Nha Trang", R.drawable.khanh_hoa));
        dsTinhThanh.add(new TinhThanh("Bac Giang", "Vung Trung du va Mien nui Bac Bo", R.drawable.bac_giang));

        // 3. Cấu hình hiển thị danh sách dọc
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerViewDS.setLayoutManager(layoutManager);

        // 4. Khởi tạo Adapter và đổ dữ liệu lên RecyclerView
        adapter = new TinhThanhAdapter(this, dsTinhThanh);
        recyclerViewDS.setAdapter(adapter);
    }
}