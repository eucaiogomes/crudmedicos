package com.senai.prova.service;

import com.senai.prova.dto.LoginDto;
import com.senai.prova.dto.UsuarioSessaoDto;
import com.senai.prova.models.UsuarioModel;
import com.senai.prova.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository usuarioRepository;

    public UsuarioSessaoDto validarLogin(LoginDto loginDto) {
        UsuarioSessaoDto usuarioSessao = new UsuarioSessaoDto();

        Optional<UsuarioModel> usuarioEncontrado = usuarioRepository.findByEmailAndSenha(
                loginDto.getEmail(),
                loginDto.getSenha());

        if (usuarioEncontrado.isPresent()) {
            usuarioSessao.setIdusuario(usuarioEncontrado.get().getId());

        }
        return usuarioSessao;

    }
}
