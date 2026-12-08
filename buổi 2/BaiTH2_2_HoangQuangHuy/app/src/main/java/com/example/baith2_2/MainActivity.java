package com.example.baith2_2;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText edtSoA, edtSoB;
    TextView txtKetQua;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtSoA = findViewById(R.id.edtSoA);
        edtSoB = findViewById(R.id.edtSoB);
        txtKetQua = findViewById(R.id.txtKetQua);
    }

    public void XuLyCong(View view) {
        String strA = edtSoA.getText().toString().trim();
        String strB = edtSoB.getText().toString().trim();

        if (strA.isEmpty() || strB.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ 2 số!", Toast.LENGTH_SHORT).show();
            return;
        }

        double a = Double.parseDouble(strA);
        double b = Double.parseDouble(strB);
        txtKetQua.setText("Kết quả: " + (a + b));
    }
}
