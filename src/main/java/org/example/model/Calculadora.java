package org.example.model;

public class Calculadora {
    public int processaOperacao(IOperation op, int v1, int v2) {
        return op.calc(v1, v2);
    }
}
