/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.prova.repository;

import com.senai.prova.models.UsuarioModel;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Marlos
 */
@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long> {
    
    //--Método para obter usuário filtrando pelo e-mail
    @Query("SELECT u FROM UsuarioModel u WHERE u.email = :email AND u.senha = :senha")
    Optional<UsuarioModel> findByEmailAndSenha(@Param("email") String email, @Param("senha") String senha);
}
