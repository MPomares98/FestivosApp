package com.example.festivosapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class PaisAdapter extends ArrayAdapter<Pais> {

    private final Context context;
    private final ArrayList<Pais> listaPaises;

    public PaisAdapter(Context context, ArrayList<Pais> listaPaises) {
        super(context, R.layout.item_pais, listaPaises);
        this.context = context;
        this.listaPaises = listaPaises;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.item_pais, parent, false);
        }

        Pais pais = listaPaises.get(position);

        TextView txtNombrePais = convertView.findViewById(R.id.txtNombrePais);
        TextView txtIsoPais = convertView.findViewById(R.id.txtIsoPais);

        txtNombrePais.setText(pais.getCountryName());
        txtIsoPais.setText(pais.getIsoCode());

        return convertView;
    }
}
