package com.sonya.spd.repository;

import com.sonya.spd.entity.Pelanggaran;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PelanggaranRepository extends JpaRepository<Pelanggaran, Long> {

}
