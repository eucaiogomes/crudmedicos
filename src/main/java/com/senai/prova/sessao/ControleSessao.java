package com.senai.prova.sessao;

import com.senai.prova.dto.UsuarioSessaoDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public class ControleSessao {

    public static void registrar(HttpServletRequest request, UsuarioSessaoDto usuarioSessao) {

        HttpSession session = request.getSession(true);

        session.setAttribute("codigoUsuario", usuarioSessao.getIdusuario());
        session.setAttribute("nomeUsuario", usuarioSessao.getNome());

    }

}
