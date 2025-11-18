package com.nun.ringkes.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
public class Layanan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nama;
    private String deskripsi;

    @Column(name = "kode_awalan")
    private String kodeAwalan;

  @OneToOne(mappedBy = "layanan")
  @JsonIgnore
private Loket loket;

public Loket getLoket() { return loket; }
public void setLoket(Loket loket) { this.loket = loket; }


    // Getter & Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getKodeAwalan() {
        return kodeAwalan;
    }

    public void setKodeAwalan(String kodeAwalan) {
        this.kodeAwalan = kodeAwalan;
    }
}
