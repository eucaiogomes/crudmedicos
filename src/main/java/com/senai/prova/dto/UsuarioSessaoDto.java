package com.senai.prova.dto;

public class UsuarioSessaoDto {

    public Long getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(Long idusuario) {
        this.idusuario = idusuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    private Long idusuario;
    private String nome;

    public UsuarioSessaoDto() {
        this.idusuario = 0l;
        this.nome = "";
    }

}
