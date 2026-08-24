package com.joaovsq.banco.interfaces.documentos;

import java.math.BigDecimal;

public interface DocumentoPagavel {

    BigDecimal getValorTotal();
    boolean estaPago();
    void quitarPagamento();

    default void imprimirRecibo() {
        System.out.println("\nRecibo de pagamento emitido.");
        System.out.println("Valor total pago: " + getValorTotal());
        System.out.println("Status do pagamento: " + (estaPago() ? "Pago" : "Não pago"));
    }

}
