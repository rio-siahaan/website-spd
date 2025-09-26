package com.sonya.spd.controller;

import java.util.List;

import com.sonya.spd.dto.PelanggaranDto;
import com.sonya.spd.service.PelanggaranService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@Controller
@SessionAttributes("nim")
@RequestMapping("/staff/")
public class PengembalianController {
    @Autowired
    private PelanggaranService pelanggaranService;

    @GetMapping("/pengembalian")
    public String kembaliBadge(Model model){
        List<PelanggaranDto>  pelanggarans =  pelanggaranService.getPelanggarans();
        model.addAttribute("pelanggarans", pelanggarans);
        return "spd/pengembalian";
    }

    @GetMapping(value = "/pengembalian/{pelanggaranId}/edit")
    public String ubahBadge(Model model, @PathVariable Long pelanggaranId){
        PelanggaranDto pelanggaran = pelanggaranService.getPelanggaran(pelanggaranId);
        if(pelanggaran == null){
            return "spd/pengembalian";
        }
        model.addAttribute("pelanggaran", pelanggaran);
        return "spd/ubah_badge";
    }

    @RequestMapping(value = "/pengembalian", method = RequestMethod.POST)
    public RedirectView simpanBadge(Model model, @ModelAttribute("pelanggaran") PelanggaranDto pelanggaranDto){
        model.addAttribute("pelanggaran", pelanggaranDto);
        pelanggaranService.savePelanggaran(pelanggaranDto);
        return new RedirectView("/staff/pengembalian");
    }
}
