/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.prova.controller;

import com.senai.prova.dto.LoginDto;
import com.senai.prova.dto.UsuarioSessaoDto;
import com.senai.prova.service.UsuarioService;
import com.senai.prova.sessao.ControleSessao;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

import static com.senai.prova.sessao.ControleSessao.registrar;

/**
 *
 * @author Marlos
 */

@Controller
public class LoginController {

    @Autowired
    UsuarioService usuarioService;

    @GetMapping("/login")
    public String exibeLogin(Model model) {

        LoginDto login = new LoginDto();
        model.addAttribute("loginDto", login);

        return "login";
    }

    @PostMapping("/login")
    public String autenticaLogin(HttpServletRequest request, @ModelAttribute("loginDto") LoginDto loginDto) {

        UsuarioSessaoDto usuarioSessaoDto = usuarioService.validarLogin(loginDto);

        if (usuarioSessaoDto.getIdusuario() != 0L) {

            ControleSessao.registrar(request, usuarioSessaoDto);
            return "redirect:listamedico";

        } else {
            return "redirect:/login?erro";
        }

    }
}
