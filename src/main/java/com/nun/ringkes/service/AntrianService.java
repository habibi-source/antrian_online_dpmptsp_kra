package com.nun.ringkes.service;

import com.nun.ringkes.dto.AntrianResponseDto;
import com.nun.ringkes.dto.RequestDto;
import com.nun.ringkes.model.Antrian;
import com.nun.ringkes.model.Layanan;
import com.nun.ringkes.repository.AntrianRepository;
import com.nun.ringkes.repository.LayananRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AntrianService {

    @Autowired
    private AntrianRepository antrianRepo;
    @Autowired
    private LayananRepository layananRepo;

    public AntrianResponseDto ambilAntrian(RequestDto request) {
    Layanan layanan = layananRepo.findById(request.getIdLayanan()).orElseThrow();

    // Hitung total antrian hari ini untuk layanan
    long count = antrianRepo.countByLayananAndTanggal(layanan, LocalDate.now());

    String kodeAwalan = layanan.getKodeAwalan();
    String nomor = String.format("%s-%03d", kodeAwalan, count + 1);

    Antrian antrian = new Antrian();
    antrian.setLayanan(layanan);
    antrian.setNomorAntrian(nomor);
    antrian.setStatus("menunggu");
    antrian.setTanggal(LocalDate.now());
    antrian.setNama(request.getNama());
    antrian.setNoTelp(request.getNoTelp());

    antrianRepo.save(antrian);

    // Hitung jumlah antrian tersisa (belum selesai/dipanggil)
    long tersisa = antrianRepo.countByLayananAndTanggalAndStatus(
        layanan, LocalDate.now(), "menunggu"
    ) - 1; // -1 karena termasuk dirinya

    AntrianResponseDto dto = new AntrianResponseDto();
    dto.setNomor(nomor);
    dto.setTanggal(LocalDate.now());
    dto.setEstimasi(tersisa + " antrian tersisa");
    dto.setLayanan(layanan.getNama());
   
// Cek apakah layanan punya loket
if (layanan.getLoket() != null) {
    dto.setLoket(layanan.getLoket().getNama());
} else {
    dto.setLoket("Belum ditentukan");
}
 dto.setId(antrian.getId());
    return dto;
}

}
