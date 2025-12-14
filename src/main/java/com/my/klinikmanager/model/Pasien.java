package com.my.klinikmanager.model;

import java.sql.Date;

public class Pasien extends User{
    private Date tanggalLahir;
    private String alamat;
    private String gender;
    
    public Pasien(){}
    
    public Pasien(int id, String username, String password, String name,
                  String email, String phone, String role, Date tanggalLahir, 
                  String alamat, String gender){
        super(id, username, password, name, email, phone, role);
        this.tanggalLahir = tanggalLahir;
        this.alamat = alamat;
        this.gender = gender;
    }
    
    public Date getTanggalLahir(){return tanggalLahir;}
    public void setTanggalLahir(Date tanggalLahir){this.tanggalLahir = tanggalLahir;}

    public String getAlamat(){return alamat;}
    public void setAlamat(String alamat){this.alamat = alamat;}

    public String getGender(){return gender;}
    public void setGender(String gender){this.gender = gender;}
    
    @Override
    public String toString() {
        return "\n=== DATA PASIEN ===" +
           "\nID            : " + id +
           "\nUsername      : " + username +
           "\nNama          : " + name +
           "\nEmail         : " + email +
           "\nNo. HP        : " + phone +
           "\nTanggal Lahir : " + tanggalLahir +
           "\nAlamat        : " + alamat +
           "\nGender        : " + gender +
           "\n====================\n";
    }

}