package com.nun.ringkes.controller;

import com.nun.ringkes.model.Layanan;
import com.nun.ringkes.repository.LayananRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/layanan")
public class LayananController {

    @Autowired
    private LayananRepository layananRepo;

    @GetMapping
    public List<Layanan> getAllLayanan() {
        return layananRepo.findAll();
    }
}
