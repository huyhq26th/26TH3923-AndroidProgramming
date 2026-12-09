package com.example.baith7_listview1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView listViewDSTinh;
    ArrayList<String> dsTenTinh = new ArrayList<String>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dsTenTinh.add("Thanh Hoa"); // Vi tri 0
        dsTenTinh.add("Ha Noi");    // Vi tri 1
        dsTenTinh.add("Khanh Hoa"); // Vi tri 2

        ArrayAdapter<String> ad = new ArrayAdapter<String>(
                this,
                android.R.layout.simple_list_item_1,
                dsTenTinh
        );

        // Tim
        listViewDSTinh = findViewById(R.id.lvDanhSachTinh);
        listViewDSTinh.setAdapter(ad);

        listViewDSTinh.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // position: Chua vi tri cua phan tu duoc click
                String tenTinhDuocChon = dsTenTinh.get(position);

                // Xu ly tuy thuoc vao bai toan yeu cau
                // O day chi Hien thong bao, nho lop Toast
                Toast.makeText(MainActivity.this, tenTinhDuocChon, Toast.LENGTH_LONG).show();
            }
        });
    }
}