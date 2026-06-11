package com.example.festivosapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class FestivoAdapter extends ArrayAdapter<Festivo> {

    private final Context context;
    private final ArrayList<Festivo> listaFestivos;

    public FestivoAdapter(Context context, ArrayList<Festivo> listaFestivos) {
        super(context, R.layout.item_festivo, listaFestivos);
        this.context = context;
        this.listaFestivos = listaFestivos;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.item_festivo, parent, false);
        }

        Festivo festivo = listaFestivos.get(position);

        TextView txtNombreFestivo = convertView.findViewById(R.id.txtNombreFestivo);
        TextView txtFechaFestivo = convertView.findViewById(R.id.txtFechaFestivo);
        TextView txtTipoFestivo = convertView.findViewById(R.id.txtTipoFestivo);

        txtNombreFestivo.setText(festivo.getNombre());
        txtFechaFestivo.setText(festivo.getFecha());
        txtTipoFestivo.setText(festivo.getTipo());

        return convertView;
    }
}
