package com.nun.ringkes.controller;

import com.nun.ringkes.model.Petugas;
import com.nun.ringkes.repository.PetugasRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private PetugasRepository petugasRepo;

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session) {

        Petugas petugas = petugasRepo.findByUsernameAndPassword(username, password)
                .orElseThrow(() -> new RuntimeException("Login gagal"));

        session.setAttribute("petugasId", petugas.getId());
        session.setAttribute("loketId", petugas.getLoket().getId());

        return "/dashboard-loket" + petugas.getLoket().getId() + ".html";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login.html";
    }
}
