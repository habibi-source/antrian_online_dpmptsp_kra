package com.nun.ringkes.repository;

import com.nun.ringkes.model.Petugas;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PetugasRepository extends JpaRepository<Petugas, Long> {
    Optional<Petugas> findByUsernameAndPassword(String username, String password);
}
