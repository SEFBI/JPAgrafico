/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.edwinbaquiax.practicaJPA.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author Admin
 */

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String codigo;
    @Column(name = "fecha_ingreso")
    private String fechaIngreso;
    @Column(name = "fecha_debaja")
    private String fechaDebaja;

    public Book() {
    }

    public Book(Long id, String title, String codigo, String fechaIngreso, String fechaDebaja) {
        this.id = id;
        this.title = title;
        this.codigo = codigo;
        this.fechaIngreso = fechaIngreso;
        this.fechaDebaja = fechaDebaja;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getFechaDebaja() {
        return fechaDebaja;
    }

    public void setFechaDebaja(String fechaDebaja) {
        this.fechaDebaja = fechaDebaja;
    }

   
    
    
}
