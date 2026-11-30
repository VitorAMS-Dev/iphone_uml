package com.dio.iphone;

/**
 * Representa um iPhone: herda os atributos básicos de Smartphone
 * e implementa as capacidades de ligação, reprodução de música
 * e navegação na internet, conforme o desafio de UML proposto.
 */
public class Iphone extends Smartphone implements Ligavel, ReprodutorMusical, NavegadorInternet {

    private boolean emLigacao;
    private boolean tocandoMusica;
    private boolean conectadoInternet;
    private String redeWifiAtual;
    private String musicaAtual;

    public Iphone(String modelo, String numeroDeSerie) {
        super("Apple", modelo, numeroDeSerie);
        this.emLigacao = false;
        this.tocandoMusica = false;
        this.conectadoInternet = false;
    }

    // ---------- Ligavel ----------

    @Override
    public void ligarPara(String numero) {
        verificarLigado();
        if (emLigacao) {
            System.out.println("[" + getIdentificacao() + "] Já existe uma ligação em andamento.");
            return;
        }
        emLigacao = true;
        System.out.println("[" + getIdentificacao() + "] Discando para " + numero + "...");
    }

    @Override
    public void atenderLigacao() {
        verificarLigado();
        emLigacao = true;
        System.out.println("[" + getIdentificacao() + "] Ligação atendida.");
    }

    @Override
    public void encerrarLigacao() {
        verificarLigado();
        if (!emLigacao) {
            System.out.println("[" + getIdentificacao() + "] Não há ligação ativa para encerrar.");
            return;
        }
        emLigacao = false;
        System.out.println("[" + getIdentificacao() + "] Ligação encerrada.");
    }

    // ---------- ReprodutorMusical ----------

    @Override
    public void tocarMusica(String nomeDaMusica) {
        verificarLigado();
        this.musicaAtual = nomeDaMusica;
        this.tocandoMusica = true;
        System.out.println("[" + getIdentificacao() + "] Tocando: " + nomeDaMusica + " 🎵");
    }

    @Override
    public void pausarMusica() {
        verificarLigado();
        if (!tocandoMusica) {
            System.out.println("[" + getIdentificacao() + "] Nenhuma música em reprodução.");
            return;
        }
        tocandoMusica = false;
        System.out.println("[" + getIdentificacao() + "] Música pausada: " + musicaAtual);
    }

    @Override
    public void pararMusica() {
        verificarLigado();
        tocandoMusica = false;
        System.out.println("[" + getIdentificacao() + "] Reprodução interrompida.");
        musicaAtual = null;
    }

    // ---------- NavegadorInternet ----------

    @Override
    public void conectarWifi(String nomeDaRede) {
        verificarLigado();
        this.redeWifiAtual = nomeDaRede;
        this.conectadoInternet = true;
        System.out.println("[" + getIdentificacao() + "] Conectado à rede Wi-Fi: " + nomeDaRede);
    }

    @Override
    public void navegarPara(String url) {
        verificarLigado();
        if (!conectadoInternet) {
            System.out.println("[" + getIdentificacao() + "] Sem conexão à internet. Conecte-se a uma rede primeiro.");
            return;
        }
        System.out.println("[" + getIdentificacao() + "] Acessando " + url + " via " + redeWifiAtual + "...");
    }

    @Override
    public void desconectarInternet() {
        verificarLigado();
        conectadoInternet = false;
        System.out.println("[" + getIdentificacao() + "] Desconectado da rede " + redeWifiAtual + ".");
        redeWifiAtual = null;
    }
}
