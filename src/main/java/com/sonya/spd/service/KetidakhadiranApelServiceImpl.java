package com.sonya.spd.service;

import java.util.List;

import com.sonya.spd.dto.KetidakhadiranApelDto;
import com.sonya.spd.entity.KetidakhadiranApel;
import com.sonya.spd.mapper.KetidakhadiranApelMapper;
import com.sonya.spd.repository.KetidakhadiranApelRepository;

import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class KetidakhadiranApelServiceImpl implements KetidakhadiranApelService {
    @Autowired
    private KetidakhadiranApelRepository ketidakhadiranApelRepository;

    @Override
    public List<KetidakhadiranApelDto> getKetidakhadiranApels() {
        List<KetidakhadiranApel> ketidakhadiranApels = ketidakhadiranApelRepository.findAll();
        List<KetidakhadiranApelDto> ketidakhadiranApelDtos = ketidakhadiranApels.stream()
                .map((ketidakhadiranApel) -> (KetidakhadiranApelMapper.mapToKetidakhadiranApelDto(ketidakhadiranApel)))
                .collect(Collectors.toList());
        return ketidakhadiranApelDtos;
    }

    @Override
    public int getTingkatKetidakhadiranApel(String tingkat){
        int count = 0;
        List<KetidakhadiranApelDto> ketidakhadiranApelDtos = getKetidakhadiranApels();
        for(KetidakhadiranApelDto ketidakhadiranApelDto : ketidakhadiranApelDtos){
            if(ketidakhadiranApelDto.getTingkat().equals(tingkat)){
                count++;
            }
        }
        return count;
    }

    @Override
    public KetidakhadiranApelDto getKetidakhadiranApel(Long ketidakhadiranApelId) {
        Optional<KetidakhadiranApel> ketidakhadiranApel = ketidakhadiranApelRepository.findById(ketidakhadiranApelId);
        if(ketidakhadiranApel.isPresent()){
            return KetidakhadiranApelMapper.mapToKetidakhadiranApelDto(ketidakhadiranApel.get());
        }else{
            return null;
        }
    }

    @Override
    public void updateKetidakhadiranApel(KetidakhadiranApelDto ketidakhadiranApelDto) {
        KetidakhadiranApel ketidakhadiranApel = KetidakhadiranApelMapper.mapToKetidakhadiranApel(ketidakhadiranApelDto);
        ketidakhadiranApelRepository.save(ketidakhadiranApel);
    }

    @Override
    public void deleteKetidakhadiranApel(Long ketidakhadiranApelId) {
        ketidakhadiranApelRepository.deleteById(ketidakhadiranApelId);
    }

    @Override
    public void saveKetidakhadiranApel(KetidakhadiranApelDto ketidakhadiranApelDto) {
        KetidakhadiranApel ketidakhadiranApel = KetidakhadiranApelMapper.mapToKetidakhadiranApel(ketidakhadiranApelDto);
        ketidakhadiranApelRepository.save(ketidakhadiranApel);
    }

}
