package com.dio.iphone;

/**
 * Contrato para dispositivos capazes de realizar e gerenciar ligações.
 */
public interface Ligavel {

    void ligarPara(String numero);

    void atenderLigacao();

    void encerrarLigacao();
}
