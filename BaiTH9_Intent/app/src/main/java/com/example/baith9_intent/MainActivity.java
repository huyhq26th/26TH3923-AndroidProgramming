package com.example.baith9_intent;

import android.Manifest;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtDuLieu;
    TextView tvKetQuaTraVe;
    Button btnSangActivity2, btnMoWeb, btnGoiDien, btnGuiSMS;

    // 1. Lắng nghe kết quả trả về (Optional results) từ Activity 2
    ActivityResultLauncher<Intent> nhanKetQuaLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String phanHoi = result.getData().getStringExtra("KEY_TRA_VE");
                    tvKetQuaTraVe.setText("Kết quả từ Activity 2: " + phanHoi);
                }
            }
    );

    // 2. Lắng nghe hộp thoại xin quyền gọi điện từ hệ thống
    ActivityResultLauncher<String> xinQuyenGoiLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            isGranted -> {
                if (isGranted) {
                    thucHienCuocGoi();
                } else {
                    Toast.makeText(this, "Bạn chưa cấp quyền gọi điện!", Toast.LENGTH_SHORT).show();
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtDuLieu = findViewById(R.id.edtDuLieu);
        tvKetQuaTraVe = findViewById(R.id.tvKetQuaTraVe);
        btnSangActivity2 = findViewById(R.id.btnSangActivity2);
        btnMoWeb = findViewById(R.id.btnMoWeb);
        btnGoiDien = findViewById(R.id.btnGoiDien);
        btnGuiSMS = findViewById(R.id.btnGuiSMS);

        // Nút 1: Explicit Intent - Chuyển sang Activity 2 kèm dữ liệu
        btnSangActivity2.setOnClickListener(v -> {
            String text = edtDuLieu.getText().toString().trim();
            if (text.isEmpty()) text = "Hoàng Quang Huy - 26TH3923";

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("KEY_GUI_DI", text);
            nhanKetQuaLauncher.launch(intent);
        });

        // Nút 2: Implicit Intent - ACTION_VIEW + Data (Mở web)
        btnMoWeb.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"));
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "Không tìm thấy trình duyệt web!", Toast.LENGTH_SHORT).show();
            }
        });

        // Nút 3: Implicit Intent - ACTION_CALL + Data (Kiểm tra quyền trước khi gọi)
        btnGoiDien.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                    == PackageManager.PERMISSION_GRANTED) {
                thucHienCuocGoi();
            } else {
                xinQuyenGoiLauncher.launch(Manifest.permission.CALL_PHONE);
            }
        });

        // Nút 4: Implicit Intent - ACTION_SENDTO + Data (Soạn tin nhắn SMS)
        btnGuiSMS.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:0123456789"));
                intent.putExtra("sms_body", "Xin chào từ BaiTH9 Intent!");
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "Không tìm thấy ứng dụng nhắn tin!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void thucHienCuocGoi() {
        try {
            Intent intent = new Intent(Intent.ACTION_CALL, Uri.parse("tel:0123456789"));
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "Thiết bị không có ứng dụng Điện thoại!", Toast.LENGTH_SHORT).show();
        } catch (SecurityException e) {
            Toast.makeText(this, "Thiếu quyền CALL_PHONE trong AndroidManifest.xml!", Toast.LENGTH_SHORT).show();
        }
    }
}