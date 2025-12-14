package com.my.klinikmanager.model;

import java.time.LocalTime;
import java.time.LocalDate;

public class Kunjungan {
    private int id;
    private int pasienId;
    private int dokterId;
    private LocalDate tanggal;
    private LocalTime jam;
    private String keluhan;
    private String diagnosis;
    private String obat;
    private String status;
    private String dokterNama;
    private String pasienNama;
    
    public Kunjungan(int id, int pasienId, int dokterId,
                     LocalDate tanggal, LocalTime jam, String keluhan, 
                     String diagnosis, String obat, String status){
        this.id = id;
        this.pasienId = pasienId;
        this.dokterId = dokterId;
        this.tanggal = tanggal;
        this.jam = jam;
        this.keluhan = keluhan;
        this.diagnosis = diagnosis;
        this.obat = obat;
        this.status = status;
    }
    
    public int getId(){return id;}
    public void setId(int id){this.id = id;}

    public int getPasienId(){return pasienId;}
    public void setPasienId(int pasienId){this.pasienId = pasienId;}

    public int getDokterId(){return dokterId;}
    public void setDokterId(int dokterId){this.dokterId = dokterId;}

    public LocalDate getTanggal(){return tanggal;}
    public void setTanggal(LocalDate tanggal){this.tanggal = tanggal;}

    public LocalTime getJam(){return jam;}
    public void setJam(LocalTime jam){this.jam = jam;}

    public String getKeluhan(){return keluhan;}
    public void setKeluhan(String keluhan){this.keluhan = keluhan;}

    public String getDiagnosis(){return diagnosis;}
    public void setDiagnosis(String diagnosis){this.diagnosis = diagnosis;}

    public String getObat(){return obat;}
    public void setObat(String obat){this.obat = obat;}

    public String getStatus(){return status;}
    public void setStatus(String status){this.status = status;}

    public String getDokterNama() {
        return dokterNama;
    }

    public void setDokterNama(String dokterNama) {
        this.dokterNama = dokterNama;
    }

    public String getPasienNama() {
        return pasienNama;
    }

    public void setPasienNama(String pasienNama) {
        this.pasienNama = pasienNama;
    }
}
