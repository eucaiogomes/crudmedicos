/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.prova.controller;

import com.senai.prova.dto.MedicoDto;
import com.senai.prova.service.MedicoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;

/**
 *
 * @author Marlos
 */

@Controller
public class CadastraMedicoController {

    @Autowired
    MedicoService medicoService;

    @GetMapping("/cadastramedico")
    public String exibeAlteraMedico(Model model, HttpServletRequest request) {

        MedicoDto medicoDto = new MedicoDto();
        model.addAttribute("medicoDto", medicoDto);

        return "cadastramedico";
    }

    @PostMapping("/cadastramedico")
    public String cadastrarMedico(@ModelAttribute("medicoDto") MedicoDto medicoDto) {

        medicoService.cadastrarMedico(medicoDto);
        return "redirect:/listamedico";
    }

}
