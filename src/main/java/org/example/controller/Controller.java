package org.example.controller;

import org.example.model.Calculadora;
import org.example.model.IOperation;

public class Controller {
    public int CalcularValor(Class<? extends IOperation> operacao, int v1, int v2) {
        try {
            IOperation op = operacao.getDeclaredConstructor().newInstance();
            Calculadora calc = new Calculadora();
            return calc.processaOperacao(op, v1, v2);
        } catch(Exception e) {
            System.out.println("ERRO: " + e.getMessage());
            return -1;
        }
    }
}
