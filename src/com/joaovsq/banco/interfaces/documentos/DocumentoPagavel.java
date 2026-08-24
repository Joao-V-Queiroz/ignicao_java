package com.joaovsq.banco.interfaces.documentos;

public interface DocumentoPagavel {

    double getValorTotal();
    boolean estaPago();
    void quitarPagamento();

    default void imprimirRecibo() {
        System.out.println("\nRecibo de pagamento emitido.");
        System.out.println("Valor total pago: " + getValorTotal());
        System.out.println("Status do pagamento: " + (estaPago() ? "Pago" : "Não pago"));
    }

}
