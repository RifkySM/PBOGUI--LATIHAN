package com.example.pbogui;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Student {
    private final StringProperty nim;
    private final StringProperty nama;
    private final StringProperty angkatan;
    private final StringProperty ipk;

    public Student(String nim, String nama, String angkatan, String ipk) {
        this.nim = new SimpleStringProperty(nim);
        this.nama = new SimpleStringProperty(nama);
        this.angkatan = new SimpleStringProperty(angkatan);
        this.ipk = new SimpleStringProperty(ipk);
    }

    // NIM
    public String getNim() {
        return nim.get();
    }

    public void setNim(String nim) {
        this.nim.set(nim);
    }

    public StringProperty nimProperty() {
        return nim;
    }

    // Nama
    public String getNama() {
        return nama.get();
    }

    public void setNama(String nama) {
        this.nama.set(nama);
    }

    public StringProperty namaProperty() {
        return nama;
    }

    // Angkatan
    public String getAngkatan() {
        return angkatan.get();
    }

    public void setAngkatan(String angkatan) {
        this.angkatan.set(angkatan);
    }

    public StringProperty angkatanProperty() {
        return angkatan;
    }

    // IPK
    public String getIpk() {
        return ipk.get();
    }

    public void setIpk(String ipk) {
        this.ipk.set(ipk);
    }

    public StringProperty ipkProperty() {
        return ipk;
    }

    @Override
    public String toString() {
        return nim.get() + "," + nama.get() + "," + angkatan.get() + "," + ipk.get();
    }
}