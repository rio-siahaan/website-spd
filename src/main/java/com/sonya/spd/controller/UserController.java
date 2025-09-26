package com.sonya.spd.controller;

import com.sonya.spd.dto.PelanggaranDto;
import com.sonya.spd.service.PelanggaranService;
import com.sonya.spd.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.List;

@Controller
@SessionAttributes("nim")
@RequestMapping("/user/")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private PelanggaranService pelanggaranService;

    public String getLogedinNim() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }

    @GetMapping("/")
    public String index(ModelMap model) {
        String nim = getLogedinNim();
        model.put("user", userService.findUserByNim(nim));
        List<PelanggaranDto> pelanggarans =  pelanggaranService.getPelanggarans();
        int banyak = pelanggarans.size();
        int banyakKembaliBadge = pelanggaranService.getStatusBadge();
        model.put("nim",nim);
        model.addAttribute("pelanggarans",  pelanggarans);
        model.addAttribute("banyakPelanggaran", banyak);
        model.addAttribute("banyakKembaliBadge", banyakKembaliBadge);
        Hari(model);
        Tingkat(model);
        getJumlahPoin(model, nim);
        return "mahasiswa/index";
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

    public void getJumlahPoin(ModelMap model, String nim){
        List<PelanggaranDto> poin = userService.getPoin(nim);
        int banyak = poin.size();
        model.addAttribute("banyak",banyak);
    }

    @GetMapping("/peraturan")
    public String peraturan(ModelMap model){
        String nim = getLogedinNim();
        model.put("user", userService.findUserByNim(nim));
        getJumlahPoin(model, nim);
        return "mahasiswa/peraturan";
    }
}