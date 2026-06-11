package com.example.festivosapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Calendar;

public class ListadoDeAnios extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_listado_de_anios);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String isoCode = getIntent().getStringExtra("isoCode");
        String nombrePais = getIntent().getStringExtra("nombrePais");

        TextView txtTituloPais = findViewById(R.id.txtTituloPais);
        txtTituloPais.setText("País: " + nombrePais);

        int anioActual = Calendar.getInstance().get(Calendar.YEAR);
        ArrayList<String> listaAnios = new ArrayList<>();
        for (int i = anioActual - 5; i <= anioActual + 5; i++) {
            listaAnios.add(String.valueOf(i));
        }

        ListView lstAnios = findViewById(R.id.lstAnios);
        AnioAdapter adapter = new AnioAdapter(this, listaAnios);
        lstAnios.setAdapter(adapter);

        lstAnios.setOnItemClickListener((parent, view, position, id) -> {
            String anioSeleccionado = (String) parent.getItemAtPosition(position);
            Intent intent = new Intent(ListadoDeAnios.this, ListadoDeFestivos.class);
            intent.putExtra("isoCode", isoCode);
            intent.putExtra("anio", anioSeleccionado);
            intent.putExtra("nombrePais", nombrePais);
            startActivity(intent);
        });
    }
}
