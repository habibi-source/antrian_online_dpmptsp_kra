package com.nun.ringkes.service;

import com.nun.ringkes.model.Antrian;
import com.nun.ringkes.repository.AntrianRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AdminAntrianService {

    @Autowired
    private AntrianRepository antrianRepo;

    public List<Antrian> getAntrianHariIni() {
        return antrianRepo.findByTanggal(LocalDate.now());
    }

    public void updateStatus(Long id, String statusBaru) {
        Antrian antrian = antrianRepo.findById(id).orElseThrow();
        antrian.setStatus(statusBaru);
        antrianRepo.save(antrian);
    }
}
