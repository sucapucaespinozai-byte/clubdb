package com.example.clubdb.controller;

import com.example.clubdb.model.Promociones;
import com.example.clubdb.service.PromocionesService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/promociones")
public class PromocionesController {
    private final PromocionesService promocionesService;
    public PromocionesController(PromocionesService promocionesService) {
        this.promocionesService = promocionesService;
    }
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("promociones", promocionesService.readAll());
        model.addAttribute("nuevaPromocion", new Promociones());
        return "Promociones/pro";
    }
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("nuevaPromocion") Promociones promocion) {
        if (promocion.getId() == null) {
            promocionesService.create(promocion);
        } else {
            promocionesService.update(promocion);
        }
        return "redirect:/promociones";
    }
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model) {
        model.addAttribute("promociones", promocionesService.readAll());
        Promociones promo = promocionesService.read(id).orElse(new Promociones());
        model.addAttribute("nuevaPromocion", promo);
        model.addAttribute("editMode", true);
        return "Promociones/pro";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id) {
        promocionesService.delete(id);
        return "redirect:/promociones";
    }
}