/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjclinicaveterinaria.models;
import  java.util.ArrayList;
import  com.poo.prjclinicaveterinaria.models.Animal;

/**
 *
 * @author julig
 */
public class Cliente extends Pessoa {
    
    private  String dataCadastro;
    private ArrayList<Animal> animais  = new ArrayList<Animal>();
    
    public Cliente(String nome, String cpf, String endereco,String dataCadastro){
        super(nome,cpf,endereco);
        this.dataCadastro = dataCadastro;

    }
   

    public String getDataCadatro() {
        return dataCadastro;
    }

    public void setDataCadatro(String dataCadatro) {
        this.dataCadastro = dataCadatro;
    }


    
    
     public  void adicionarAnimal(Animal novoAnimal){
        this.animais.add(novoAnimal);
        
    }
    
    public ArrayList<Animal> getAnimais(){
        return animais;
      
    }
    
}
