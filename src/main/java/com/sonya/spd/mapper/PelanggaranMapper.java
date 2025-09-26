package com.sonya.spd.mapper;

import com.sonya.spd.dto.PelanggaranDto;
import com.sonya.spd.entity.Pelanggaran;

public class PelanggaranMapper {
    public static PelanggaranDto mapToPelanggaranDto(Pelanggaran mingguDisiplin){
        PelanggaranDto mingguDisiplinDto = PelanggaranDto.builder()
                .id(mingguDisiplin.getId())
                .hari(mingguDisiplin.getHari())
                .tingkat(mingguDisiplin.getTingkat())
                .kelas(mingguDisiplin.getKelas())
                .nim(mingguDisiplin.getNim())
                .pelapor(mingguDisiplin.getPelapor())
                .nama(mingguDisiplin.getNama())
                .jenisPelanggaran(mingguDisiplin.getJenisPelanggaran())
                .poin(mingguDisiplin.getPoin())
                .statusBadge(mingguDisiplin.getStatusBadge())
                .kategori(mingguDisiplin.getKategori())
                .createdAt(mingguDisiplin.getCreatedAt())
                .updatedAt(mingguDisiplin.getUpdatedAt())
                .build();

        return mingguDisiplinDto;
    }

    public static Pelanggaran mapToPelanggaran(PelanggaranDto mingguDisiplinDto){
        Pelanggaran mingguDisiplin = Pelanggaran.builder()
                .id(mingguDisiplinDto.getId())
                .hari(mingguDisiplinDto.getHari())
                .tingkat(mingguDisiplinDto.getTingkat())
                .nim(mingguDisiplinDto.getNim())
                .kelas(mingguDisiplinDto.getKelas())
                .pelapor(mingguDisiplinDto.getPelapor())
                .nama(mingguDisiplinDto.getNama())
                .jenisPelanggaran(mingguDisiplinDto.getJenisPelanggaran())
                .poin(mingguDisiplinDto.getPoin())
                .statusBadge(mingguDisiplinDto.getStatusBadge())
                .kategori(mingguDisiplinDto.getKategori())
                .createdAt(mingguDisiplinDto.getCreatedAt())
                .updatedAt(mingguDisiplinDto.getUpdatedAt())
                .build();

        return mingguDisiplin;
    }
}
