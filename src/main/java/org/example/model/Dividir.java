package org.example.model;

public class Dividir implements IOperation{

    public int calc(int a, int b) {
        if(b != 0) {
            return a / b;
        } else {
            System.out.println("Não é possível efetuar divisão por zero!");
            System.out.println("Tente outro valor!");
        }
        return -1;
    }

}
