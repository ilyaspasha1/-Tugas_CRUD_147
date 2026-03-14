package com.tugas.tugas_crud_147.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class KtpRequest {
    private String nomorKtp;
    private String namaLengkap;
    private String alamat;
    private LocalDate tanggalLahir;
    private String jenisKelamin;
}