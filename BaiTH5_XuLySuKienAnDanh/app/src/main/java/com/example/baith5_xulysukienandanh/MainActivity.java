package com.example.baith5_xulysukienandanh;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editTextSo1;
    EditText editTextSo2;
    EditText editTextKQ;
    Button nutCong, nutTru, nutNhan, nutChia;

    void TimDieuKhien() {
        editTextSo1 = findViewById(R.id.edtSo1);
        editTextSo2 = findViewById(R.id.edtSo2);
        editTextKQ = findViewById(R.id.edtKetQua);
        nutCong = findViewById(R.id.btnCong);
        nutTru = findViewById(R.id.btnTru);
        nutNhan = findViewById(R.id.btnNhan);
        nutChia = findViewById(R.id.btnChia);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TimDieuKhien();

        nutCong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                XULY_CONG();
            }
        });

        nutTru.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                XULY_TRU();
            }
        });

        nutNhan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                XULY_NHAN();
            }
        });

        nutChia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                XULY_CHIA();
            }
        });
    }

    void XULY_CONG() {
        String so1 = editTextSo1.getText().toString().trim();
        String so2 = editTextSo2.getText().toString().trim();
        if (so1.isEmpty() || so2.isEmpty()) {
            editTextKQ.setText("Vui lòng nhập đủ 2 số");
            return;
        }
        float num1 = Float.parseFloat(so1);
        float num2 = Float.parseFloat(so2);
        editTextKQ.setText(String.valueOf(num1 + num2));
    }

    void XULY_TRU() {
        String so1 = editTextSo1.getText().toString().trim();
        String so2 = editTextSo2.getText().toString().trim();
        if (so1.isEmpty() || so2.isEmpty()) {
            editTextKQ.setText("Vui lòng nhập đủ 2 số");
            return;
        }
        float num1 = Float.parseFloat(so1);
        float num2 = Float.parseFloat(so2);
        editTextKQ.setText(String.valueOf(num1 - num2));
    }

    void XULY_NHAN() {
        String so1 = editTextSo1.getText().toString().trim();
        String so2 = editTextSo2.getText().toString().trim();
        if (so1.isEmpty() || so2.isEmpty()) {
            editTextKQ.setText("Vui lòng nhập đủ 2 số");
            return;
        }
        float num1 = Float.parseFloat(so1);
        float num2 = Float.parseFloat(so2);
        editTextKQ.setText(String.valueOf(num1 * num2));
    }

    void XULY_CHIA() {
        String so1 = editTextSo1.getText().toString().trim();
        String so2 = editTextSo2.getText().toString().trim();
        if (so1.isEmpty() || so2.isEmpty()) {
            editTextKQ.setText("Vui lòng nhập đủ 2 số");
            return;
        }
        float num1 = Float.parseFloat(so1);
        float num2 = Float.parseFloat(so2);
        if (num2 == 0) {
            editTextKQ.setText("Không thể chia cho 0");
            return;
        }
        editTextKQ.setText(String.valueOf(num1 / num2));
    }
}