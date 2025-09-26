package com.sonya.spd.mapper;

import com.sonya.spd.dto.KetidakhadiranApelDto;
import com.sonya.spd.entity.KetidakhadiranApel;

public class KetidakhadiranApelMapper {
    public static KetidakhadiranApelDto mapToKetidakhadiranApelDto(KetidakhadiranApel ketidakhadiranApel){
        KetidakhadiranApelDto ketidakhadiranApelDto = KetidakhadiranApelDto.builder()
                .id(ketidakhadiranApel.getId())
                .tingkat((ketidakhadiranApel.getTingkat()))
                .kelas(ketidakhadiranApel.getKelas())
                .nim(ketidakhadiranApel.getNim())
                .nama(ketidakhadiranApel.getNama())
                .keterangan(ketidakhadiranApel.getKeterangan())
                .bukti(ketidakhadiranApel.getBukti())
                .createdAt(ketidakhadiranApel.getCreatedAt())
                .updatedAt(ketidakhadiranApel.getUpdatedAt())
                .build();

        return ketidakhadiranApelDto;
    }

    public static KetidakhadiranApel mapToKetidakhadiranApel(KetidakhadiranApelDto ketidakhadiranApelDto){
        KetidakhadiranApel ketidakhadiranApel = KetidakhadiranApel.builder()
                .id(ketidakhadiranApelDto.getId())
                .tingkat(ketidakhadiranApelDto.getTingkat())
                .kelas(ketidakhadiranApelDto.getKelas())
                .nim(ketidakhadiranApelDto.getNim())
                .nama(ketidakhadiranApelDto.getNama())
                .keterangan(ketidakhadiranApelDto.getKeterangan())
                .bukti(ketidakhadiranApelDto.getBukti())
                .createdAt(ketidakhadiranApelDto.getCreatedAt())
                .updatedAt(ketidakhadiranApelDto.getUpdatedAt())
                .build();

        return ketidakhadiranApel;

    }
}



