# Modelando o iPhone com UML — Funções de Músicas, Chamadas e Internet

Projeto Java orientado a objetos que modela um iPhone, demonstrando o uso de
**herança**, **interfaces** e **polimorfismo**, conforme proposto no desafio de UML.

## Estrutura (modularizada por responsabilidade)

```
src/com/dio/iphone/
├── Smartphone.java          # Classe abstrata: atributos e comportamentos comuns a qualquer celular
├── Ligavel.java              # Interface: contrato de chamadas
├── ReprodutorMusical.java    # Interface: contrato de reprodução de música
├── NavegadorInternet.java    # Interface: contrato de navegação na internet
├── Iphone.java                # Classe concreta: herda de Smartphone e implementa as 3 interfaces
└── Main.java                  # Classe de demonstração (ponto de entrada)
```

## Conceitos de POO aplicados

- **Abstração**: `Smartphone` é uma classe abstrata com o comportamento e estado básico (ligar/desligar).
- **Herança**: `Iphone` herda de `Smartphone`.
- **Interfaces / Polimorfismo de contrato**: `Ligavel`, `ReprodutorMusical` e `NavegadorInternet`
  separam as três responsabilidades exigidas no desafio (chamadas, música e internet),
  permitindo que qualquer outro dispositivo (ex.: `Android`) implemente os mesmos contratos.
- **Encapsulamento**: atributos privados, acesso controlado por getters e métodos de negócio.
- **Tratamento de estado**: o dispositivo precisa estar ligado para usar qualquer função
  (lança `IllegalStateException` caso contrário).

## Como compilar e executar

```bash
cd src
javac com/dio/iphone/*.java -d ../out
java -cp ../out com.dio.iphone.Main
```

## Diagrama UML (resumo textual)

```
Smartphone (abstract)
 ├── Iphone implements Ligavel, ReprodutorMusical, NavegadorInternet

<<interface>> Ligavel
 + ligarPara(numero)
 + atenderLigacao()
 + encerrarLigacao()

<<interface>> ReprodutorMusical
 + tocarMusica(nomeDaMusica)
 + pausarMusica()
 + pararMusica()

<<interface>> NavegadorInternet
 + conectarWifi(rede)
 + navegarPara(url)
 + desconectarInternet()
```
