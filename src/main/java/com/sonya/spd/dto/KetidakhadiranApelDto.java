package com.sonya.spd.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KetidakhadiranApelDto {
    private Long id;

    @NotEmpty(message = "Tingkat is required")
    private String tingkat;

    @NotEmpty(message = "Kelas is required")
    private String kelas;

    @NotEmpty(message = "NIM is required")
    private String nim;

    @NotEmpty(message = "Nama is required")
    private String nama;

    @NotEmpty(message = "Keterangan is required")
    private String keterangan;

    @NotEmpty(message = "Bukti is required")
    private String bukti;

    @NotEmpty(message = "Poin is required")
    private int poin;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private Date createdAt;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private Date updatedAt;
}
