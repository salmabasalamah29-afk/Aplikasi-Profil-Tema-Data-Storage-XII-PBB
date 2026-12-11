package com.example.profiltema_xii;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class MainActivity extends AppCompatActivity {

    // Nama file SharedPreferences (satu file per aplikasi, MODE_PRIVATE)
    private static final String SHARED_PREF_FILE = "com.example.profiltemaprefs.prefs";
    private static final String KEY_NAMA = "nama_panggilan";
    private static final String KEY_MODE_GELAP = "mode_gelap";

    private SharedPreferences mPreferences;

    // Komponen UI
    private LinearLayout rootLayout;
    private TextView tvJudul, tvSapaan, tvLabelNama;
    private EditText etNama;
    private SwitchCompat switchTema;
    private Button btnSimpan, btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Hubungkan view dengan ID di XML
        rootLayout = findViewById(R.id.root_layout);
        tvJudul = findViewById(R.id.tv_judul);
        tvSapaan = findViewById(R.id.tv_sapaan);
        tvLabelNama = findViewById(R.id.tv_label_nama);
        etNama = findViewById(R.id.et_nama);
        switchTema = findViewById(R.id.switch_tema);
        btnSimpan = findViewById(R.id.btn_simpan);
        btnReset = findViewById(R.id.btn_reset);

        // Inisialisasi SharedPreferences dengan MODE_PRIVATE
        mPreferences = getSharedPreferences(SHARED_PREF_FILE, MODE_PRIVATE);

        // Pulihkan data tersimpan saat aplikasi dibuka
        muatDataTersimpan();

        // Ubah tampilan tema langsung saat switch digeser
        switchTema.setOnCheckedChangeListener((buttonView, isChecked) -> terapkanTema(isChecked));

        // Tombol Simpan: simpan nama & status mode gelap ke SharedPreferences
        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                simpanData();
                Toast.makeText(MainActivity.this, "Profil dan tema tersimpan", Toast.LENGTH_SHORT).show();
            }
        });

        // Tombol Reset: hapus semua data di SharedPreferences dengan clear()
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = mPreferences.edit();
                editor.clear();
                editor.apply();

                etNama.setText("");
                switchTema.setChecked(false);
                terapkanTema(false);
                tvSapaan.setText("Halo, Tamu!");

                Toast.makeText(MainActivity.this, "Data berhasil di-reset", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void muatDataTersimpan() {
        String namaTersimpan = mPreferences.getString(KEY_NAMA, "");
        boolean modeGelapTersimpan = mPreferences.getBoolean(KEY_MODE_GELAP, false);

        etNama.setText(namaTersimpan);
        switchTema.setChecked(modeGelapTersimpan);
        terapkanTema(modeGelapTersimpan);
        perbaruiSapaan(namaTersimpan);
    }

    private void simpanData() {
        String namaInput = etNama.getText().toString().trim();
        boolean isModeGelap = switchTema.isChecked();

        SharedPreferences.Editor editor = mPreferences.edit();
        editor.putString(KEY_NAMA, namaInput);
        editor.putBoolean(KEY_MODE_GELAP, isModeGelap);
        editor.apply();

        perbaruiSapaan(namaInput);
    }

    private void perbaruiSapaan(String nama) {
        if (nama == null || nama.isEmpty()) {
            tvSapaan.setText("Halo, Tamu!");
        } else {
            tvSapaan.setText("Halo, " + nama + "!");
        }
    }

    private void terapkanTema(boolean isDark) {
        if (isDark) {
            rootLayout.setBackgroundColor(Color.parseColor("#181A20"));
            tvJudul.setTextColor(Color.parseColor("#FFFFFF"));
            tvSapaan.setTextColor(Color.parseColor("#E0E0E0"));
            tvLabelNama.setTextColor(Color.parseColor("#E0E0E0"));
            etNama.setTextColor(Color.parseColor("#FFFFFF"));
            etNama.setHintTextColor(Color.parseColor("#9E9E9E"));
            switchTema.setTextColor(Color.parseColor("#FFFFFF"));
        } else {
            rootLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvJudul.setTextColor(Color.parseColor("#111111"));
            tvSapaan.setTextColor(Color.parseColor("#333333"));
            tvLabelNama.setTextColor(Color.parseColor("#222222"));
            etNama.setTextColor(Color.parseColor("#111111"));
            etNama.setHintTextColor(Color.parseColor("#888888"));
            switchTema.setTextColor(Color.parseColor("#111111"));
        }
    }
}