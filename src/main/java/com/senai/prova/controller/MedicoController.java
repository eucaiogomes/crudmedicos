/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.prova.controller;

import com.senai.prova.dto.MedicoDto;
import com.senai.prova.service.MedicoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Prof. Marlos
 * @Description: API para realizar o recebimento das requisições de "cadastro"
 *               "atualização" e "exclusão" de médicos
 * @Metodos:
 *           POST /medico : Criar recurso novo
 *           POST /medico/{id} : Atualizar recurso existente
 *           DELETE /medico/{id} : Excluir recruso existente
 */

@RestController
@RequestMapping("/medico")
public class MedicoController {

    @Autowired
    MedicoService medicoService;

    @DeleteMapping("/{id}")
    public void deletarMedico(@PathVariable Long id) {
        medicoService.deletarMedico(id);
    }

}