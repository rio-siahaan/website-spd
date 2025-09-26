package com.sonya.spd.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "pelanggaran")
public class Pelanggaran {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String hari;

    @Column(nullable = false)
    private String pelapor;

    @Column(nullable = false)
    private String tingkat;

    @Column(nullable = false)
    private String kelas;

    @Column(nullable = false)
    private String nim;

    @Column(nullable = false)
    private String nama;

    @Column(nullable = false)
    private String jenisPelanggaran;

    @Column(nullable = false)
    private int poin;

    @Column(nullable = false)
    private String statusBadge;

    @Column(nullable = false)
    private String kategori;

    @Column(nullable = false)
    @CreationTimestamp
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private Date createdAt;

    @Column(nullable = false)
    @UpdateTimestamp
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private Date updatedAt;
}
