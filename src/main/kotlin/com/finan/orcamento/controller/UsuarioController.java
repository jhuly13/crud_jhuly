package com.finan.orcamento.controller;

import com.finan.orcamento.model.UsuarioModel;
import com.finan.orcamento.repositories.UsuarioRepository;
import com.finan.orcamento.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public String getUsuarioPage(Model model) {
        model.addAttribute("usuarioModel", new UsuarioModel());
        List<UsuarioModel> usuarios = usuarioService.buscarUsuario();
        model.addAttribute("usuarios", usuarios);
        return "usuarioPage";
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<UsuarioModel> cadastraUsuario(@ModelAttribute UsuarioModel usuarioModel) {
        return ResponseEntity.ok(usuarioService.cadastrarUsuario(usuarioModel));
    }

    @GetMapping("/{id:\\\\d+}")
    public String getUsuarioParaEdicao(@PathVariable("id") Long id, Model model) {
        UsuarioModel usuario = usuarioService.buscaId(id);
        model.addAttribute("usuarioModel", usuario);

        List<UsuarioModel> usuarios = usuarioService.buscarUsuario();
        model.addAttribute("usuarios", usuarios);

        return "usuarioPage";
    }

    // Rota de pesquisa por nome
    @GetMapping("/buscarPorNome")
    public String buscarPorNome(@RequestParam("nome") String nome, Model model) {
        UsuarioModel usuarioEncontrado = usuarioService.buscarPorNome(nome);

        if (usuarioEncontrado != null) {
            model.addAttribute("usuarios", Collections.singletonList(usuarioEncontrado));
        } else {
            model.addAttribute("usuarios", Collections.emptyList());
        }

        model.addAttribute("usuarioModel", new UsuarioModel());
        return "usuarioPage";
    }

}
