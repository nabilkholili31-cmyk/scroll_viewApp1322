package com.example.scroll_viewapp;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText inputJumlah;
    Button btnPesan, btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi
        inputJumlah = findViewById(R.id.inputJumlah);
        btnPesan = findViewById(R.id.btnPesan);
        btnReset = findViewById(R.id.btnReset);

        // Tombol Pesan
        btnPesan.setOnClickListener(v -> {
            String jumlahStr = inputJumlah.getText().toString().trim();

            if (TextUtils.isEmpty(jumlahStr)) {
                Toast.makeText(this, "Masukkan jumlah pesanan!", Toast.LENGTH_SHORT).show();
                return;
            }

            int jumlah = Integer.parseInt(jumlahStr);

            if (jumlah <= 0) {
                Toast.makeText(this, "Jumlah harus lebih dari 0", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Pesan " + jumlah + " telur asin berhasil! 🥚",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Tombol Reset
        btnReset.setOnClickListener(v -> {
            inputJumlah.setText("");
            Toast.makeText(this, "Input direset", Toast.LENGTH_SHORT).show();
        });
    }
}