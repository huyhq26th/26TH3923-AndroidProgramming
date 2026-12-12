package com.example.baith9_intent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView tvNhanDuLieu;
    EditText edtPhanHoi;
    Button btnTraKetQua;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvNhanDuLieu = findViewById(R.id.tvNhanDuLieu);
        edtPhanHoi = findViewById(R.id.edtPhanHoi);
        btnTraKetQua = findViewById(R.id.btnTraKetQua);

        // Nhận dữ liệu từ Activity 1 gửi sang
        String duLieuNhan = getIntent().getStringExtra("KEY_GUI_DI");
        tvNhanDuLieu.setText("Activity 1 gửi: " + duLieuNhan);

        // Đóng gói kết quả trả về cho Activity 1
        btnTraKetQua.setOnClickListener(v -> {
            String phanHoi = edtPhanHoi.getText().toString().trim();
            if (phanHoi.isEmpty()) phanHoi = "Đã xác nhận thông tin!";

            Intent returnIntent = new Intent();
            returnIntent.putExtra("KEY_TRA_VE", phanHoi);
            setResult(RESULT_OK, returnIntent);
            finish();
        });
    }
}