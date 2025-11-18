package com.nun.ringkes.controller;

import com.nun.ringkes.model.*;
import com.nun.ringkes.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/rating")
public class RatingController {

    @Autowired private RatingRepository ratingRepo;
    @Autowired private AntrianRepository antrianRepo;

    @PostMapping
    public String beriRating(@RequestParam Long antrianId,
                             @RequestParam int nilai,
                             @RequestParam(required = false) String komentar) {
        if (ratingRepo.existsByAntrian_Id(antrianId)) {
            return "Rating sudah diberikan sebelumnya.";
        }

        Antrian antrian = antrianRepo.findById(antrianId).orElseThrow();

        Rating rating = new Rating();
        rating.setAntrian(antrian);
        rating.setNilai(nilai);
        rating.setKomentar(komentar);
        rating.setWaktu(LocalDateTime.now());

        ratingRepo.save(rating);

        return "Rating berhasil disimpan";
    }
}
