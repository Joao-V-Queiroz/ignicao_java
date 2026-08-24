package com.joaovsq.banco.app;

import java.math.BigDecimal;

public class TesteCalculo {
    static void main() {
        //Tipo double não é totalmente precisa para cálculos financeiros, por que ele use o sistema binário para representar números decimais, o que pode levar a erros de arredondamento.
        // Para cálculos financeiros, é recomendado usar BigDecimal, que oferece precisão arbitrária e evita problemas de arredondamento.
        double x = 1.0;
        x = x - 0.10;
        x = x - 0.20;
        x = x - 0.30;
        System.out.println("Resultado com double: " + x);

        // Usando BigDecimal para cálculos financeiros
        BigDecimal y = new BigDecimal("1.0");
        y = y.subtract(new BigDecimal("0.10"));
        y = y.subtract(new BigDecimal("0.20"));
        y = y.subtract(new BigDecimal("0.30"));
        System.out.println("Resultado com BigDecimal: " + y);
    }
}
