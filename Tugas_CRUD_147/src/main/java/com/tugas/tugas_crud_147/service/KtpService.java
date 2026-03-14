package com.tugas.tugas_crud_147.service;

import com.tugas.tugas_crud_147.dto.KtpDto;
import com.tugas.tugas_crud_147.dto.KtpRequest;
import java.util.List;

public interface KtpService {
    KtpDto addKtp(KtpRequest request);
    List<KtpDto> getAllKtp();
    KtpDto getKtpById(Integer id);
    KtpDto updateKtp(Integer id, KtpRequest request);
    void deleteKtp(Integer id);
}