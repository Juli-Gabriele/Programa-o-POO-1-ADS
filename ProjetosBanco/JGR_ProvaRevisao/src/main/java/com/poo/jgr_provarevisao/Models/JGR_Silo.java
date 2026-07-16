/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_provarevisao.Models;

import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_Silo {
    private int id;
    private String descricao;
    private  Double capacidade_maxima;
    private Double volume_atual;
    private List<JGR_Carga> cargas;

    public JGR_Silo() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getCapacidade_maxima() {
        return capacidade_maxima;
    }

    public void setCapacidade_maxima(Double capacidade_maxima) {
        this.capacidade_maxima = capacidade_maxima;
    }

    public Double getVolume_atual() {
        return volume_atual;
    }

    public void setVolume_atual(Double volume_atual) {
        this.volume_atual = volume_atual;
    }

    public List<JGR_Carga> getCargas() {
        return cargas;
    }

    public void setCargas(List<JGR_Carga> cargas) {
        this.cargas = cargas;
    }
    
    
    
    
    
    
}
