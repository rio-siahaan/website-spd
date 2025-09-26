package com.sonya.spd.controller;

import com.sonya.spd.dto.PelanggaranDto;
import com.sonya.spd.service.PelanggaranService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;
import java.util.List;

@Controller
@SessionAttributes("nim")
public class PelanggaranController {
    @Autowired
    private PelanggaranService pelanggaranService;

    @GetMapping("/staff/pelanggaran/mingguDisiplin")
    public String mingguDisiplin(Model model){
        model.addAttribute("pelanggaran", new PelanggaranDto());
        return "spd/minggu_disiplin";
    }

    @GetMapping("/staff/pelanggaran/operasiRutin")
    public String operasiRutin(Model model){
        model.addAttribute("pelanggaran", new PelanggaranDto());
        return "spd/operasi_rutin";
    }

    @RequestMapping(value = "/staff/pelanggaran", method = RequestMethod.POST)
    public RedirectView savePelanggaran(Model model, @ModelAttribute("pelanggaran") PelanggaranDto pelanggaranDto) {
        model.addAttribute("pelanggaran", pelanggaranDto);
        pelanggaranService.savePelanggaran(pelanggaranDto);
        return new RedirectView("/staff/");
    }

    @GetMapping("/staff/laporan/pelanggaran")
    public String  pelanggaran(Model model) {
        List<PelanggaranDto> pelanggarans = pelanggaranService.getPelanggarans();
        model.addAttribute("pelanggarans", pelanggarans);
        return "spd/laporan_pelanggaran";
    }

    @GetMapping("/staff/pelanggaran/{pelanggaranId}/edit")
    public String ubahpelanggaran(Model model, @PathVariable Long pelanggaranId){
        PelanggaranDto pelanggaran = pelanggaranService.getPelanggaran(pelanggaranId);
        model.addAttribute("pelanggaran", pelanggaran);
        return "spd/edit_laporan_pelanggaran";
    }

    @GetMapping("/staff/pelanggaran/{pelanggaranId}/delete")
    public RedirectView hapuspelanggaran(@PathVariable Long pelanggaranId){
        pelanggaranService.deletePelanggaran(pelanggaranId);
        return new RedirectView("/staff/laporan/pelanggaran");
    }


}