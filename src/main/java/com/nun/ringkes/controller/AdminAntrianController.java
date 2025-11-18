package com.nun.ringkes.controller;

import com.nun.ringkes.model.Antrian;
import com.nun.ringkes.model.Loket;
import com.nun.ringkes.repository.AntrianRepository;
import com.nun.ringkes.repository.LoketRepository;
import com.nun.ringkes.service.AdminAntrianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin/antrian")
public class AdminAntrianController {

    @Autowired
    private LoketRepository loketRepo;
    
    @Autowired
    private AntrianRepository antrianRepo;

    @Autowired
    private AdminAntrianService adminAntrianService;

    @GetMapping
    public List<Antrian> getAntrianHariIni() {
        return adminAntrianService.getAntrianHariIni();
    }

    @PostMapping("/panggil/{id}")
    public String panggil(@PathVariable Long id) {
        adminAntrianService.updateStatus(id, "dipanggil");
        return "Antrian dipanggil";
    }

    @PostMapping("/lewati/{id}")
    public String lewati(@PathVariable Long id) {
        adminAntrianService.updateStatus(id, "dilewati");
        return "Antrian dilewati";
    }

    @PostMapping("/selesai/{id}")
    public String selesai(@PathVariable Long id) {
        adminAntrianService.updateStatus(id, "selesai");
        return "Antrian diselesaikan";
    }

    @GetMapping("/loket/{id}")
    public List<Antrian> getAntrianByLoket(@PathVariable Long id) {
        Loket loket = loketRepo.findById(id).orElseThrow();
        return antrianRepo.findByLayananAndTanggal(loket.getLayanan(), LocalDate.now());
    }

}
