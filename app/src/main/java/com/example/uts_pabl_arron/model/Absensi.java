package com.example.uts_pabl_arron.model;

public class Absensi {
    private String Nama, Kelas, Keterangan, Waktu;

    public Absensi(){}

    public Absensi(String nama, String kelas, String keterangan, String waktu) {
        Nama = nama;
        Kelas = kelas;
        Keterangan = keterangan;
        Waktu = waktu;
    }

    public String getNama() {
        return Nama;
    }

    public void setNama(String nama) {
        Nama = nama;
    }

    public String getKelas() {
        return Kelas;
    }

    public void setKelas(String kelas) {
        Kelas = kelas;
    }

    public String getKeterangan() {
        return Keterangan;
    }

    public void setKeterangan(String keterangan) {
        Keterangan = keterangan;
    }

    public String getWaktu() {
        return Waktu;
    }

    public void setWaktu(String waktu) {
        Waktu = waktu;
    }
}
