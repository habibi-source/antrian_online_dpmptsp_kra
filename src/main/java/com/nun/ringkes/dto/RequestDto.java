package com.nun.ringkes.dto;

public class RequestDto {
    private Long idLayanan;

    private String nama;
    private String noTelp;

    // Getter & Setter
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNoTelp() {
        return noTelp;
    }

    public void setNoTelp(String noTelp) {
        this.noTelp = noTelp;
    }

    public Long getIdLayanan() {
        return idLayanan;
    }

    public void setIdLayanan(Long idLayanan) {
        this.idLayanan = idLayanan;
    }
}
