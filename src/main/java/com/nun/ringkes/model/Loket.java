package com.nun.ringkes.model;

import jakarta.persistence.*;

@Entity
public class Loket {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nama;      // contoh: "Loket 1"
    private String petugas;   // contoh: "Pak Ahmad"

    @OneToOne
    private Layanan layanan;

    // Getter & Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getPetugas() { return petugas; }
    public void setPetugas(String petugas) { this.petugas = petugas; }

    public Layanan getLayanan() { return layanan; }
    public void setLayanan(Layanan layanan) { this.layanan = layanan; }
}
