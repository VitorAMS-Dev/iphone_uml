package com.dio.iphone;

/**
 * Contrato para dispositivos capazes de se conectar e navegar na internet.
 */
public interface NavegadorInternet {

    void conectarWifi(String nomeDaRede);

    void navegarPara(String url);

    void desconectarInternet();
}
