/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.prova.controller;

import com.senai.prova.dto.MedicoDto;
import com.senai.prova.service.MedicoService;
import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author Marlos
 */

@Controller
@RequestMapping("/listamedico")
public class ListaMedicoController {

    @Autowired
    MedicoService medicoService;

    @GetMapping
    public String exibeAlteraMedico(Model model, HttpServletRequest request) {

        // --Fazer: Validar sessão

        List<MedicoDto> ListaMedicoDto = medicoService.listarMedicos();

        model.addAttribute("listaMedicos", ListaMedicoDto);

        return "listamedico";
    }
}
