package com.joaovsq.banco.interfaces.documentos;

public interface DocumentoEstornavel extends DocumentoPagavel {

    void estornarPagamento();

    default void imprimirReciboEstorno() {
        System.out.println("\nRecibo de estorno emitido.");
        System.out.println("Valor total estornado: " + getValorTotal());
    }
}
