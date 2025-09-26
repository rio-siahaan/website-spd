package com.sonya.spd.service;

import com.sonya.spd.dto.PelanggaranDto;
import java.util.List;

public interface PelanggaranService {
    public List<PelanggaranDto> getPelanggarans();
    public int getHariPelanggaran(String hari);
    public int getTingkatPelanggaran(String tingkat);
    public int getStatusBadge();
    public PelanggaranDto getPelanggaran(Long  pelanggaranId);
    public void updatePelanggaran(PelanggaranDto  pelanggaranDto);
    public void deletePelanggaran(Long  pelanggaranId);
    public void savePelanggaran(PelanggaranDto  pelanggaranDto);
}
