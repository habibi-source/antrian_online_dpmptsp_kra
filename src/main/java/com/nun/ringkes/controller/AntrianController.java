package com.nun.ringkes.controller;

import com.nun.ringkes.dto.AntrianResponseDto;
import com.nun.ringkes.dto.RequestDto;
import com.nun.ringkes.model.Antrian;
import com.nun.ringkes.model.Layanan;
import com.nun.ringkes.repository.AntrianRepository;
import com.nun.ringkes.repository.LayananRepository;
import com.nun.ringkes.service.AntrianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/antrian")
public class AntrianController {

    @Autowired
    private AntrianService antrianService;

    @Autowired
    private LayananRepository layananRepo;

    @Autowired
    private AntrianRepository antrianRepo;

    @PostMapping("/ambil")
    public AntrianResponseDto ambilAntrian(@RequestBody RequestDto request) {
        return antrianService.ambilAntrian(request);
    }

    @GetMapping("/berlangsung")
    public Map<String, String> getAntrianSedangBerlangsung() {
        List<Layanan> layananList = layananRepo.findAll();
        Map<String, String> result = new LinkedHashMap<>();

        for (Layanan layanan : layananList) {
            Optional<Antrian> sedangDipanggil = antrianRepo
                .findFirstByLayananAndTanggalAndStatusOrderByNomorAntrianDesc(
                    layanan, LocalDate.now(), "dipanggil"
                );

            result.put(
                layanan.getNama(),
                sedangDipanggil.map(Antrian::getNomorAntrian).orElse("Belum ada")
            );
        }

        return result;
    }
    @GetMapping("/statistik")
public Map<String, Long> getStatistikHariIni() {
    List<Layanan> layananList = layananRepo.findAll();
    Map<String, Long> result = new LinkedHashMap<>();

    for (Layanan layanan : layananList) {
        long jumlah = antrianRepo.countByLayananAndTanggalAndStatus(
            layanan,
            LocalDate.now(),
            "selesai"
        );
        result.put(layanan.getNama(), jumlah);
    }

    return result;
}
@GetMapping("/status")
public Map<String, String> statusAntrian(@RequestParam Long id) {
    Antrian antrian = antrianRepo.findById(id).orElseThrow();
    return Map.of("status", antrian.getStatus());
}


}
