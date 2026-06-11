package com.example.festivosapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ListadoDePaises extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_listado_de_paises);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lstPaises = findViewById(R.id.lstPaises);

        ArrayList<Pais> listaPaises = getIntent().getParcelableArrayListExtra("paises");

        if (listaPaises != null && !listaPaises.isEmpty()) {
            PaisAdapter adapter = new PaisAdapter(this, listaPaises);
            lstPaises.setAdapter(adapter);
        } else {
            Toast.makeText(this, "No hay datos", Toast.LENGTH_SHORT).show();
        }

        lstPaises.setOnItemClickListener((parent, view, position, id) -> {
            Pais pais = (Pais) parent.getItemAtPosition(position);
            Intent intent = new Intent(ListadoDePaises.this, ListadoDeAnios.class);
            intent.putExtra("isoCode", pais.getIsoCode());
            intent.putExtra("nombrePais", pais.getCountryName());
            startActivity(intent);
        });
    }
}
