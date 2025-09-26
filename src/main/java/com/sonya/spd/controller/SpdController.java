package com.sonya.spd.controller;

import com.sonya.spd.dto.PelanggaranDto;
import com.sonya.spd.service.PelanggaranService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.List;

@Controller
@SessionAttributes("nim")
@RequestMapping("/staff/")
public class SpdController {
    @Autowired
    private PelanggaranService  pelanggaranService;

    public String getLogedinNim() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }

    @GetMapping("/")
    public String index(ModelMap model){
        String nim = getLogedinNim();
        List<PelanggaranDto>  pelanggarans =  pelanggaranService.getPelanggarans();
        int banyak = pelanggarans.size();
        int banyakKembaliBadge = pelanggaranService.getStatusBadge();
        model.put("nim",nim);
        model.addAttribute("pelanggarans",  pelanggarans);
        model.addAttribute("banyakPelanggaran", banyak);
        model.addAttribute("banyakKembaliBadge", banyakKembaliBadge);
        Hari(model);
        Tingkat(model);
        return "spd/index";
    }

    public void Hari(ModelMap model){
        int senin =  pelanggaranService.getHariPelanggaran("Senin");
        int selasa =  pelanggaranService.getHariPelanggaran("Selasa");
        int rabu =  pelanggaranService.getHariPelanggaran("Rabu");
        int kamis =  pelanggaranService.getHariPelanggaran("Kamis");
        int jumat =  pelanggaranService.getHariPelanggaran("Jumat");
        model.addAttribute("senin", senin);
        model.addAttribute("selasa", selasa);
        model.addAttribute("rabu", rabu);
        model.addAttribute("kamis", kamis);
        model.addAttribute("jumat", jumat);
    }

    public void Tingkat(ModelMap model){
        int tingkat1 =  pelanggaranService.getTingkatPelanggaran("Tingkat 1");
        int tingkat2 =  pelanggaranService.getTingkatPelanggaran("Tingkat 2");
        int tingkat3 =  pelanggaranService.getTingkatPelanggaran("Tingkat 3");
        int tingkat4 =  pelanggaranService.getTingkatPelanggaran("Tingkat 4");
        model.addAttribute("tingkat1", tingkat1);
        model.addAttribute("tingkat2", tingkat2);
        model.addAttribute("tingkat3", tingkat3);
        model.addAttribute("tingkat4", tingkat4);
    }


    @GetMapping("/rekapitulasi")
    public String rekap(Model model){
        List<PelanggaranDto>  pelanggarans =  pelanggaranService.getPelanggarans();
        model.addAttribute("pelanggarans", pelanggarans);
        return "spd/rekapitulasi";
    }


}
