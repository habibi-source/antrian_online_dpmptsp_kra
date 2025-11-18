package com.nun.ringkes.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int nilai;
    private String komentar;
    private LocalDateTime waktu;

    @OneToOne
    @JoinColumn(name = "antrian_id")
    private Antrian antrian;

    // Getters & Setters
        public Long getId() {
        return id;
    }
    public int getNilai() {
        return nilai;
    }
    public String getKomentar() {
        return komentar;
    }
    public LocalDateTime getWaktu() {
        return waktu;
    }
    public Antrian getAntrian() {
        return antrian;
    }
    // Setters
    public void setId(Long id) {
        this.id = id;
    }
    public void setNilai(int nilai) {
        this.nilai = nilai;
    }
    public void setKomentar(String komentar) {
        this.komentar = komentar;
    }
    public void setWaktu(LocalDateTime waktu) {
        this.waktu = waktu;
    }
    public void setAntrian(Antrian antrian) {
        this.antrian = antrian;
    }
}
