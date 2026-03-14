package com.tugas.tugas_crud_147.repository;

import com.tugas.tugas_crud_147.entity.Ktp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KtpRepository extends JpaRepository<Ktp, Integer> {
}