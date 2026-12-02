package br.edu.fatec.mototech_api.model;

import jakarta.persistence.Entity;

@Entity
public class Triciclo extends Veiculo {

    private Boolean possuiBauCarga;

    public Triciclo() {}

    public Boolean getPossuiBauCarga() { return possuiBauCarga; }
    public void setPossuiBauCarga(Boolean possuiBauCarga) { this.possuiBauCarga = possuiBauCarga; }
}