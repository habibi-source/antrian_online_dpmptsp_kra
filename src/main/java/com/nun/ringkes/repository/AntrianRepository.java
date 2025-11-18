package com.nun.ringkes.repository;

import com.nun.ringkes.model.Antrian;
import com.nun.ringkes.model.Layanan;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


public interface AntrianRepository extends JpaRepository<Antrian, Long> {
    
    @Query("SELECT COUNT(a) FROM Antrian a WHERE a.layanan.id = :idLayanan AND a.tanggal = :tanggal")
    int countByLayananToday(@Param("idLayanan") Long idLayanan, @Param("tanggal") LocalDate tanggal);

    List<Antrian> findByTanggal(LocalDate tanggal);

    long countByLayananAndTanggal(Layanan layanan, LocalDate now);

    List<Antrian> findByLayananAndTanggal(Layanan layanan, LocalDate now);

    Optional<Antrian> findFirstByLayananAndTanggalAndStatusOrderByNomorAntrianDesc(Layanan layanan, LocalDate tanggal, String status);
    long countByLayananAndTanggalAndStatus(Layanan layanan, LocalDate tanggal, String status);

}

