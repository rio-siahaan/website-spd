package com.sonya.spd.service;

import com.sonya.spd.dto.KetidakhadiranApelDto;
import java.util.List;

public interface KetidakhadiranApelService {
    public List<KetidakhadiranApelDto> getKetidakhadiranApels();
    public int getTingkatKetidakhadiranApel(String tingkat);
    public KetidakhadiranApelDto getKetidakhadiranApel(Long ketidakhadiranApelId);
    public void updateKetidakhadiranApel(KetidakhadiranApelDto ketidakhadiranApelDto);
    public void deleteKetidakhadiranApel(Long ketidakhadiranApelId);
    public void saveKetidakhadiranApel(KetidakhadiranApelDto ketidakhadiranApelDto);
}
