package com.example.clubdb.controller;

import com.example.clubdb.model.Redenciones;
import com.example.clubdb.model.Promociones;
import com.example.clubdb.model.Usuarios;
import com.example.clubdb.service.RedencionesService;
import com.example.clubdb.service.PromocionesService;
import com.example.clubdb.service.UsuariosService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/redenciones")
public class RedencionesController {
    private final RedencionesService redencionesService;
    private final PromocionesService promocionesService;
    private final UsuariosService usuariosService;
    public RedencionesController(RedencionesService redencionesService,
                                 PromocionesService promocionesService,
                                 UsuariosService usuariosService) {
        this.redencionesService = redencionesService;
        this.promocionesService = promocionesService;
        this.usuariosService = usuariosService;
    }
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("redenciones", redencionesService.readAll());
        model.addAttribute("promociones", promocionesService.readAll());
        model.addAttribute("usuarios", usuariosService.readAll());

        Redenciones nuevaRedencion = new Redenciones();
        nuevaRedencion.setRedimido(0);

        model.addAttribute("nuevaRedencion", nuevaRedencion);
        return "Redenciones/red";
    }
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("nuevaRedencion") Redenciones redencion) {
        if (redencion.getId() == null) {
            redencionesService.create(redencion);
        } else {
            redencionesService.update(redencion);
        }
        return "redirect:/redenciones";
    }
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model) {
        model.addAttribute("redenciones", redencionesService.readAll());
        model.addAttribute("promociones", promocionesService.readAll());
        model.addAttribute("usuarios", usuariosService.readAll());

        Redenciones red = redencionesService.read(id).orElse(new Redenciones());
        model.addAttribute("nuevaRedencion", red);
        model.addAttribute("editMode", true);
        return "Redenciones/red";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id) {
        redencionesService.delete(id);
        return "redirect:/redenciones";
    }
}
