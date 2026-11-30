package com.dio.iphone;

/**
 * Contrato para dispositivos capazes de reproduzir músicas.
 */
public interface ReprodutorMusical {

    void tocarMusica(String nomeDaMusica);

    void pausarMusica();

    void pararMusica();
}
