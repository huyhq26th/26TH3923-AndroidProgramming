package com.example.baith6_xulysukien_tinhtong;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText edtSoA, edtSoB, edtKetQua;
    Button btnTinhTong;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtSoA = findViewById(R.id.edtSoA);
        edtSoB = findViewById(R.id.edtSoB);
        edtKetQua = findViewById(R.id.edtKetQua);
        btnTinhTong = findViewById(R.id.btnTinhTong);

        btnTinhTong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String strA = edtSoA.getText().toString().trim();
                String strB = edtSoB.getText().toString().trim();

                if (strA.isEmpty() || strB.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập đủ 2 số!", Toast.LENGTH_SHORT).show();
                    return;
                }

                double a = Double.parseDouble(strA);
                double b = Double.parseDouble(strB);
                double tong = a + b;

                edtKetQua.setText(String.valueOf(tong));
            }
        });
    }
}
