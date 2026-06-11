package com.example.festivosapp;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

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

public class ListadoDeFestivos extends AppCompatActivity {

    private static final String API_KEY = "4UaPmzMwqG2eINIOdQzFt3CbhrRVGHth";
    private static final String BASE_URL = "https://calendarific.com/api/v2";

    private ListView lstFestivos;
    private ArrayList<Festivo> listaFestivos = new ArrayList<>();
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_listado_de_festivos);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String isoCode = getIntent().getStringExtra("isoCode");
        String anio = getIntent().getStringExtra("anio");
        String nombrePais = getIntent().getStringExtra("nombrePais");

        TextView txtTituloFestivos = findViewById(R.id.txtTituloFestivos);
        txtTituloFestivos.setText("Festivos: " + nombrePais + " - " + anio);

        lstFestivos = findViewById(R.id.lstFestivos);
        requestQueue = Volley.newRequestQueue(this);

        String url = BASE_URL + "/holidays?api_key=" + API_KEY
                + "&country=" + isoCode
                + "&year=" + anio;

        requestDatos(url);
    }

    private void requestDatos(String url) {
        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        parserJson(response);
                    } catch (Exception e) {
                        Toast.makeText(this, "Error al parsear datos: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                },
                error -> Toast.makeText(this, "Error de red: " + error.getMessage(), Toast.LENGTH_LONG).show()
        );

        requestQueue.add(request);
    }

    private void parserJson(JSONObject response) throws Exception {
        listaFestivos.clear();

        JSONArray holidays = response.getJSONObject("response").getJSONArray("holidays");

        for (int i = 0; i < holidays.length(); i++) {
            JSONObject holiday = holidays.getJSONObject(i);

            String nombre = holiday.getString("name");
            String descripcion = holiday.optString("description", "");
            String fecha = holiday.getJSONObject("date").getString("iso");
            String tipo = holiday.getJSONArray("type").optString(0, "N/A");

            listaFestivos.add(new Festivo(nombre, descripcion, fecha, tipo));
        }

        if (!listaFestivos.isEmpty()) {
            FestivoAdapter adapter = new FestivoAdapter(this, listaFestivos);
            lstFestivos.setAdapter(adapter);
        } else {
            Toast.makeText(this, "No hay festivos para este año", Toast.LENGTH_SHORT).show();
        }
    }
}
