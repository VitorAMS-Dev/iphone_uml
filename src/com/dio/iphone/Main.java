package com.dio.iphone;

public class Main {

    public static void main(String[] args) {
        Iphone meuIphone = new Iphone("15 Pro Max", "SN-2024-XYZ");

        System.out.println("=== Demonstração do iPhone (UML: Música, Chamadas e Internet) ===\n");

        meuIphone.ligarDispositivo();

        System.out.println("\n--- Funções de Internet ---");
        meuIphone.conectarWifi("MinhaCasa_5G");
        meuIphone.navegarPara("https://www.dio.me");

        System.out.println("\n--- Funções de Música ---");
        meuIphone.tocarMusica("Bohemian Rhapsody - Queen");
        meuIphone.pausarMusica();
        meuIphone.pararMusica();

        System.out.println("\n--- Funções de Chamada ---");
        meuIphone.ligarPara("+55 11 99999-0000");
        meuIphone.encerrarLigacao();
        meuIphone.atenderLigacao();
        meuIphone.encerrarLigacao();

        System.out.println("\n--- Finalizando ---");
        meuIphone.desconectarInternet();
        meuIphone.desligarDispositivo();

        System.out.println("\n--- Tentando usar dispositivo desligado (tratamento de erro) ---");
        try {
            meuIphone.tocarMusica("Teste");
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
