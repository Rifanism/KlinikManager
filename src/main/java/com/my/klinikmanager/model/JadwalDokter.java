package com.my.klinikmanager.model;

import java.time.LocalTime;

public class JadwalDokter {
    private int id;
    private int dokterId;
    private String hari;
    private LocalTime jamMulai;
    private LocalTime jamSelesai;
    
    public JadwalDokter(int id, int dokterId, String hari, LocalTime jamMulai, LocalTime jamSelesai){
        this.id = id;
        this.dokterId = dokterId;
        this.hari = hari;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }
    
     public int getId(){return id;}
    public void setId(int id){this.id = id;}

    public int getDokterId(){return dokterId;}
    public void setDokterId(int dokterId){this.dokterId = dokterId;}

    public String getHari(){return hari;}
    public void setHari(String hari){this.hari = hari;}

    public LocalTime getJamMulai(){return jamMulai;}
    public void setJamMulai(LocalTime jamMulai){this.jamMulai = jamMulai;}

    public LocalTime getJamSelesai(){return jamSelesai;}
    public void setJamSelesai(LocalTime jamSelesai){this.jamSelesai = jamSelesai;}
}