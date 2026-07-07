package com.example.clubdb.controller;

import com.example.clubdb.service.PromocionesService;
import com.example.clubdb.service.RedencionesService;
import com.example.clubdb.service.UsuariosService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.stream.StreamSupport;
@Controller
public class VistaController {
    private final PromocionesService promocionesService;
    private final RedencionesService redencionesService;
    private final UsuariosService usuariosService;
    public VistaController(PromocionesService promocionesService,
                           RedencionesService redencionesService,
                           UsuariosService usuariosService) {
        this.promocionesService = promocionesService;
        this.redencionesService = redencionesService;
        this.usuariosService = usuariosService;
    }
    @GetMapping("/")
    public String index(Model model) {
        long totalUsuarios = StreamSupport.stream(usuariosService.readAll().spliterator(), false).count();
        long totalPromos = StreamSupport.stream(promocionesService.readAll().spliterator(), false).count();
        long totalRedenciones = StreamSupport.stream(redencionesService.readAll().spliterator(), false).count();
        model.addAttribute("totalUsuarios", totalUsuarios);
        model.addAttribute("totalPromos", totalPromos);
        model.addAttribute("totalRedenciones", totalRedenciones);
        return "index";
    }
}