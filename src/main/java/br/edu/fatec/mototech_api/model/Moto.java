package br.edu.fatec.mototech_api.model;

import jakarta.persistence.Entity;

@Entity
public class Moto extends Veiculo {

    private Integer cilindradas;

    public Moto() {}

    public Integer getCilindradas() { return cilindradas; }
    public void setCilindradas(Integer cilindradas) { this.cilindradas = cilindradas; }
}