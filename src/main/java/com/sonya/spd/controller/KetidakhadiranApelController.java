package com.sonya.spd.controller;

import com.sonya.spd.dto.KetidakhadiranApelDto;
import com.sonya.spd.service.KetidakhadiranApelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;
import java.util.List;

@Controller
@SessionAttributes("nim")
public class KetidakhadiranApelController {
    @Autowired
    private KetidakhadiranApelService ketidakhadiranApelService;

    @GetMapping("/staff/pelanggaran/ketidakhadiranApel")
    public String index(Model model){
        List<KetidakhadiranApelDto> ketidakhadiranApels = ketidakhadiranApelService.getKetidakhadiranApels();
        model.addAttribute("tidakHadir", ketidakhadiranApels);
        return "spd/apel_tingkat";
    }

    @RequestMapping(value = "/staff/pelanggaran/ketidakhadiranApel", method = RequestMethod.POST)
    public RedirectView add(Model model, @ModelAttribute KetidakhadiranApelDto ketidakhadiranApelDto){
        model.addAttribute("tidakHadirs", ketidakhadiranApelDto);
        ketidakhadiranApelService.saveKetidakhadiranApel(ketidakhadiranApelDto);
        return new RedirectView("/staff/laporan/absensi");
    }

    @GetMapping("/staff/laporan/absensi")
    public String laporanAbsensi(Model model){
        List<KetidakhadiranApelDto> ketidakhadiranApels = ketidakhadiranApelService.getKetidakhadiranApels();
        model.addAttribute("tidakHadirs", ketidakhadiranApels);
        return "spd/laporan_absensi";
    }

    @GetMapping("/staff/laporan/absensi/{tidakHadirId}/edit")
    public String editLaporanAbsensi(Model model, @PathVariable Long tidakHadirId){
        KetidakhadiranApelDto ketidakhadiranApel = ketidakhadiranApelService.getKetidakhadiranApel(tidakHadirId);
        model.addAttribute("tidakHadir", ketidakhadiranApel);
        return "spd/edit_laporan_absensi";
    }

    @GetMapping("/staff/laporan/absensi/{tidakHadirId}/delete")
    public RedirectView deleteLaporanAbsensi(@PathVariable Long tidakHadirId){
        ketidakhadiranApelService.deleteKetidakhadiranApel(tidakHadirId);
        return new RedirectView("/staff/laporan/absensi");
    }

}
