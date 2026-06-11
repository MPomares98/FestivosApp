package com.example.festivosapp;

import android.os.Parcel;
import android.os.Parcelable;

public class Pais implements Parcelable {

    private String countryName;
    private String isoCode;

    public Pais(String countryName, String isoCode) {
        this.countryName = countryName;
        this.isoCode = isoCode;
    }

    protected Pais(Parcel in) {
        countryName = in.readString();
        isoCode = in.readString();
    }

    public static final Creator<Pais> CREATOR = new Creator<Pais>() {
        @Override
        public Pais createFromParcel(Parcel in) {
            return new Pais(in);
        }

        @Override
        public Pais[] newArray(int size) {
            return new Pais[size];
        }
    };

    public String getCountryName() { return countryName; }
    public String getIsoCode() { return isoCode; }

    @Override
    public int describeContents() { return 0; }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(countryName);
        dest.writeString(isoCode);
    }
}
