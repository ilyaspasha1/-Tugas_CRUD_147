package com.tugas.tugas_crud_147.service.impl;

import com.tugas.tugas_crud_147.dto.KtpDto;
import com.tugas.tugas_crud_147.dto.KtpRequest;
import com.tugas.tugas_crud_147.entity.Ktp;
import com.tugas.tugas_crud_147.mapper.KtpMapper;
import com.tugas.tugas_crud_147.repository.KtpRepository;
import com.tugas.tugas_crud_147.service.KtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class KtpServiceImpl implements KtpService {

    private final KtpRepository ktpRepository;

    @Override
    public KtpDto addKtp(KtpRequest request) {
        Ktp ktp = KtpMapper.INSTANCE.toKtpEntity(request);
        return KtpMapper.INSTANCE.toKtpDto(ktpRepository.save(ktp));
    }

    @Override
    public List<KtpDto> getAllKtp() {
        return ktpRepository.findAll().stream().map(KtpMapper.INSTANCE::toKtpDto).collect(Collectors.toList());
    }

    @Override
    public KtpDto getKtpById(Integer id) {
        Ktp ktp = ktpRepository.findById(id).orElseThrow(() -> new RuntimeException("KTP not found"));
        return KtpMapper.INSTANCE.toKtpDto(ktp);
    }

    @Override
    public KtpDto updateKtp(Integer id, KtpRequest request) {
        Ktp ktp = ktpRepository.findById(id).orElseThrow(() -> new RuntimeException("KTP not found"));
        ktp.setNomorKtp(request.getNomorKtp());
        ktp.setNamaLengkap(request.getNamaLengkap());
        ktp.setAlamat(request.getAlamat());
        ktp.setTanggalLahir(request.getTanggalLahir());
        ktp.setJenisKelamin(request.getJenisKelamin());
        return KtpMapper.INSTANCE.toKtpDto(ktpRepository.save(ktp));
    }

    @Override
    public void deleteKtp(Integer id) {
        ktpRepository.deleteById(id);
    }
}