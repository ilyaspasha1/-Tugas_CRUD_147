package com.tugas.tugas_crud_147.mapper;

import com.tugas.tugas_crud_147.dto.KtpDto;
import com.tugas.tugas_crud_147.entity.Ktp;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface KtpMapper {
    KtpMapper INSTANCE = Mappers.getMapper(KtpMapper.class);

    KtpDto toKtpDto(Ktp ktp);
    Ktp toKtpEntity(com.tugas.tugas_crud_147.dto.KtpRequest request);
}