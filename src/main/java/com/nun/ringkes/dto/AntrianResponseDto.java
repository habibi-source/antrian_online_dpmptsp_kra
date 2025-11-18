package com.nun.ringkes.dto;

import java.time.LocalDate;

public class AntrianResponseDto {
    private String nomor;
    private LocalDate tanggal;
    private String estimasi;
    private String layanan;
private String loket;
private Long id;

    // Getter & Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

// getter & setter
public String getLoket() {
    return loket;
}

public void setLoket(String loket) {
    this.loket = loket;
}

    // getter & setter
    public String getLayanan() {
        return layanan;
    }

    public void setLayanan(String layanan) {
        this.layanan = layanan;
    }

    // Getter Setter
    public String getNomor() {
        return nomor;
    }

    public void setNomor(String nomor) {
        this.nomor = nomor;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public String getEstimasi() {
        return estimasi;
    }

    public void setEstimasi(String estimasi) {
        this.estimasi = estimasi;
    }
}
