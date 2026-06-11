package com.example.festivosapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String API_KEY = "4UaPmzMwqG2eINIOdQzFt3CbhrRVGHth";
    private static final String BASE_URL = "https://calendarific.com/api/v2";

    private Button btnCargarPaises;
    private Button btnVerListado;
    private TextView txtEstado;

    private ArrayList<Pais> listaPaises = new ArrayList<>();
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnCargarPaises = findViewById(R.id.btnCargarPaises);
        btnVerListado = findViewById(R.id.btnVerListado);
        txtEstado = findViewById(R.id.txtEstado);

        btnVerListado.setVisibility(View.INVISIBLE);
        requestQueue = Volley.newRequestQueue(this);

        btnCargarPaises.setOnClickListener(v -> cargarPaises());

        btnVerListado.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListadoDePaises.class);
            intent.putParcelableArrayListExtra("paises", listaPaises);
            startActivity(intent);
        });
    }

    private void cargarPaises() {
        txtEstado.setText("Cargando países...");
        btnCargarPaises.setEnabled(false);

        String url = BASE_URL + "/countries?api_key=" + API_KEY;

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        listaPaises.clear();
                        JSONArray countries = response.getJSONObject("response").getJSONArray("countries");

                        for (int i = 0; i < countries.length(); i++) {
                            JSONObject obj = countries.getJSONObject(i);
                            String nombre = obj.optString("country_name", "");
                            String iso = obj.optString("iso-3166", "");
                            listaPaises.add(new Pais(nombre, iso));
                        }

                        txtEstado.setText("Países cargados: " + listaPaises.size());
                        btnVerListado.setVisibility(View.VISIBLE);
                        btnCargarPaises.setEnabled(true);

                    } catch (Exception e) {
                        txtEstado.setText("Error al parsear datos: " + e.getMessage());
                        btnCargarPaises.setEnabled(true);
                    }
                },
                error -> {
                    txtEstado.setText("Error de red: " + error.getMessage());
                    btnCargarPaises.setEnabled(true);
                }
        );

        requestQueue.add(request);
    }
}
