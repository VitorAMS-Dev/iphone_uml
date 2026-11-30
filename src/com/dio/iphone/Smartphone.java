package com.dio.iphone;

/**
 * Classe abstrata que define os atributos e comportamentos
 * comuns a qualquer smartphone, independente do fabricante.
 */
public abstract class Smartphone {

    private final String marca;
    private final String modelo;
    private final String numeroDeSerie;
    private boolean ligado;

    protected Smartphone(String marca, String modelo, String numeroDeSerie) {
        this.marca = marca;
        this.modelo = modelo;
        this.numeroDeSerie = numeroDeSerie;
        this.ligado = false;
    }

    public void ligarDispositivo() {
        this.ligado = true;
        System.out.println("[" + getIdentificacao() + "] Dispositivo ligado.");
    }

    public void desligarDispositivo() {
        this.ligado = false;
        System.out.println("[" + getIdentificacao() + "] Dispositivo desligado.");
    }

    protected void verificarLigado() {
        if (!ligado) {
            throw new IllegalStateException(
                "O dispositivo " + getIdentificacao() + " está desligado. Ligue-o antes de usar essa função.");
        }
    }

    public String getIdentificacao() {
        return marca + " " + modelo + " (SN: " + numeroDeSerie + ")";
    }

    public boolean isLigado() {
        return ligado;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }
}
