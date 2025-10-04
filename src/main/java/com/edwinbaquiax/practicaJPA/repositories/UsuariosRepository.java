/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.edwinbaquiax.practicaJPA.repositories;

import com.edwinbaquiax.practicaJPA.models.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Admin
 */
@Repository
public interface UsuariosRepository extends JpaRepository<Usuario, Long>{
  boolean existsByNombreAndContraseña(String nombre, String contraseña);
}
