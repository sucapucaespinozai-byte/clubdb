package com.example.clubdb.controller;

import com.example.clubdb.model.Usuarios;
import com.example.clubdb.service.UsuariosService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuariosController {

    private final UsuariosService usuariosService;

    public UsuariosController(UsuariosService usuariosService) {
        this.usuariosService = usuariosService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuariosService.readAll());
        model.addAttribute("nuevoUsuario", new Usuarios());
        
        model.addAttribute("editMode", false);
        
        return "Usuarios/usu";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("nuevoUsuario") Usuarios usuario) {
        if (usuario.getId() == null) {
            usuario.setSalt("default_salt");
            usuariosService.create(usuario);
        } else {
            Usuarios existing = usuariosService.read(usuario.getId()).orElse(null);
            if (existing != null) {
                if (usuario.getPassword() == null || usuario.getPassword().isEmpty()) {
                    usuario.setPassword(existing.getPassword());
                }
                if (usuario.getSalt() == null || usuario.getSalt().isEmpty()) {
                    usuario.setSalt(existing.getSalt());
                }
            }
            usuariosService.update(usuario);
        }
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model) {
        model.addAttribute("usuarios", usuariosService.readAll());
        Usuarios usuario = usuariosService.read(id).orElse(new Usuarios());
        model.addAttribute("nuevoUsuario", usuario);
        model.addAttribute("editMode", true);
        return "Usuarios/usu";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id) {
        usuariosService.delete(id);
        return "redirect:/usuarios";
    }
}