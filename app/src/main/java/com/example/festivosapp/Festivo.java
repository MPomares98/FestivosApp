package com.example.festivosapp;

import android.os.Parcel;
import android.os.Parcelable;

public class Festivo implements Parcelable {

    private String nombre;
    private String descripcion;
    private String fecha;
    private String tipo;

    public Festivo(String nombre, String descripcion, String fecha, String tipo) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.tipo = tipo;
    }

    protected Festivo(Parcel in) {
        nombre = in.readString();
        descripcion = in.readString();
        fecha = in.readString();
        tipo = in.readString();
    }

    public static final Creator<Festivo> CREATOR = new Creator<Festivo>() {
        @Override
        public Festivo createFromParcel(Parcel in) {
            return new Festivo(in);
        }

        @Override
        public Festivo[] newArray(int size) {
            return new Festivo[size];
        }
    };

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getFecha() { return fecha; }
    public String getTipo() { return tipo; }

    @Override
    public int describeContents() { return 0; }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(nombre);
        dest.writeString(descripcion);
        dest.writeString(fecha);
        dest.writeString(tipo);
    }
}
