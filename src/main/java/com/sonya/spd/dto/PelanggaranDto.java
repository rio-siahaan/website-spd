package com.sonya.spd.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PelanggaranDto {
    private Long id;

    @NotEmpty(message = "Hari is required")
    private String hari;

    @NotEmpty(message = "Pelapor is required")
    private String pelapor;

    @NotEmpty(message = "Tingkat is required")
    private String tingkat;

    @NotEmpty(message = "Kelas is required")
    private String kelas;

    @NotEmpty(message = "NIM is required")
    private String nim;

    @NotEmpty(message = "Nama is required")
    private String nama;

    @NotEmpty(message = "JenisPelanggaran is required")
    private String jenisPelanggaran;

    @NotEmpty(message = "Poin is required")
    private int poin;

    @NotEmpty(message = "StatusBadge is required")
    private String statusBadge;

    @NotEmpty(message = "Kategori is required")
    private String kategori;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private Date createdAt;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private Date updatedAt;
}
