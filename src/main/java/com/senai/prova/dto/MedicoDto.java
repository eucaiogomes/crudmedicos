package com.senai.prova.dto;

import lombok.Data;

/**
 *
 * @author Marlos
 */

public class MedicoDto {

    private Long idmedico;

    private String nome;

    private String especialidade;

    public MedicoDto() {
    }

    public Long getIdmedico() {
        return idmedico;
    }

    public void setIdmedico(Long idmedico) {
        this.idmedico = idmedico;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
}
