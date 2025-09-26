package com.sonya.spd.service;

import java.util.List;
import com.sonya.spd.entity.Pelanggaran;
import com.sonya.spd.dto.PelanggaranDto;
import com.sonya.spd.mapper.PelanggaranMapper;
import com.sonya.spd.repository.PelanggaranRepository;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PelanggaranServiceImpl implements PelanggaranService {
    @Autowired
    private PelanggaranRepository  pelanggaranRepository;

    @Override
    public List<PelanggaranDto> getPelanggarans() {
        List<Pelanggaran>  pelanggarans =  pelanggaranRepository.findAll();
        List<PelanggaranDto>  pelanggaransDtos =  pelanggarans.stream()
                .map(( pelanggaran) -> (PelanggaranMapper.mapToPelanggaranDto( pelanggaran)))
                .collect(Collectors.toList());
        return  pelanggaransDtos;
    }

    @Override
    public int getHariPelanggaran(String hari) {
        int count = 0;
        List<PelanggaranDto>  pelanggaranDtos = getPelanggarans();
        for(PelanggaranDto  pelanggaranDto :  pelanggaranDtos){
            if( pelanggaranDto.getHari().equals(hari)){
                count++;
            }
        }
        return count;
    }

    @Override
    public int getTingkatPelanggaran(String tingkat){
        int count = 0;
        List<PelanggaranDto>  pelanggaranDtos = getPelanggarans();
        for(PelanggaranDto  pelanggaranDto :  pelanggaranDtos){
            if( pelanggaranDto.getTingkat().equals(tingkat)){
                count++;
            }
        }
        return count;
    }

    @Override
    public PelanggaranDto getPelanggaran(Long  pelanggaranId) {
        Optional<Pelanggaran>  pelanggaran =  pelanggaranRepository.findById( pelanggaranId);
        if( pelanggaran.isPresent()){
            return PelanggaranMapper.mapToPelanggaranDto( pelanggaran.get());
        }else{
            return null;
        }
    }

    @Override
    public int getStatusBadge(){
        int count = 0;
        List<PelanggaranDto>  pelanggaranDtos = getPelanggarans();
        for(PelanggaranDto pelanggaranDto : pelanggaranDtos){
            if(pelanggaranDto.getStatusBadge().equals("Sudah Kembali")){
                count++;
            }
        }
        return count;
    }

    @Override
    public void updatePelanggaran(PelanggaranDto  pelanggaranDto) {
        Pelanggaran  pelanggaran = PelanggaranMapper.mapToPelanggaran( pelanggaranDto);
         pelanggaranRepository.save( pelanggaran);
    }

    @Override
    public void deletePelanggaran(Long  pelanggaranId) {
         pelanggaranRepository.deleteById( pelanggaranId);
    }

    @Override
    public void savePelanggaran(PelanggaranDto  pelanggaranDto) {
        Pelanggaran  pelanggaran = PelanggaranMapper.mapToPelanggaran( pelanggaranDto);
         pelanggaranRepository.save( pelanggaran);
    }


}
