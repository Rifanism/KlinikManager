package com.my.klinikmanager.model;

public class Dokter extends User{
    private String spesialis;
    private String nomorIzin;
    
    public Dokter(int id, String username, String password, String name,
                  String email, String phone, String role,
                  String spesialis, String nomorIzin){
        super(id, username, password, name, email, phone, role);
        this.spesialis = spesialis;
        this.nomorIzin = nomorIzin;
    }
    
    public String getSpesialis(){return spesialis;}
    public void setSpesialis(String spesialis){this.spesialis = spesialis;}

    public String getNomorIzin(){return nomorIzin;}
    public void setNomorIzin(String nomorIzin){this.nomorIzin = nomorIzin;}
}