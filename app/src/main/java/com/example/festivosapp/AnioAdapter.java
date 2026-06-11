package com.example.festivosapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class AnioAdapter extends ArrayAdapter<String> {

    private final Context context;
    private final ArrayList<String> listaAnios;

    public AnioAdapter(Context context, ArrayList<String> listaAnios) {
        super(context, R.layout.item_anio, listaAnios);
        this.context = context;
        this.listaAnios = listaAnios;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.item_anio, parent, false);
        }

        String anio = listaAnios.get(position);

        TextView txtAnio = convertView.findViewById(R.id.txtAnio);
        txtAnio.setText(anio);

        return convertView;
    }
}
