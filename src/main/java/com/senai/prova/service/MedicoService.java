package com.senai.prova.service;

import com.senai.prova.repository.MedicoRepository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.prova.dto.MedicoDto;
import com.senai.prova.models.MedicoModel;
import com.senai.prova.repository.UsuarioRepository;

@Service
public class MedicoService {

    @Autowired
    MedicoRepository medicoRepository;

    // criar

    public void cadastrarMedico(MedicoDto medicoDto) {

        MedicoModel medicoModel = new MedicoModel();
        medicoModel.setNome(medicoDto.getNome());
        medicoModel.setEspecialidade(medicoDto.getEspecialidade());
        medicoRepository.save(medicoModel);

    }

    // listar

    public List<MedicoDto> listarMedicos() {

        List<MedicoModel> listaModel = new ArrayList<>();
        List<MedicoDto> ListaMedicoDto = new ArrayList<>();

        listaModel = medicoRepository.findAll();

        for (MedicoModel m : listaModel) {
            MedicoDto medicoDto = new MedicoDto();
            medicoDto.setIdmedico(m.getId());
            medicoDto.setNome(m.getNome());
            medicoDto.setEspecialidade(m.getEspecialidade());
            ListaMedicoDto.add(medicoDto);
        }

        return ListaMedicoDto;

    }

    public void deletarMedico(Long idmedico) {
        medicoRepository.deleteById(idmedico);

    }
}
