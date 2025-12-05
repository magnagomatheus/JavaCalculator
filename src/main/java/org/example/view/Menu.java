package org.example.view;
import org.example.controller.Controller;
import org.example.model.IOperation;
import org.reflections.Reflections;

import java.lang.reflect.*;
import java.util.*;

public class Menu {

    public static void showMenu() {
        Reflections reflection = new Reflections("org.example.model");

        Set<Class<? extends IOperation>> classesOperacoes = reflection.getSubTypesOf(IOperation.class);
        List<Class<? extends IOperation>> operacoes = new ArrayList<>(classesOperacoes);

        Scanner s = new Scanner(System.in);
        int choice = -1;

        do {
            try {
                System.out.println("Escolha uma opção: ");
                int i = 1;
                for (Class<? extends IOperation> o : operacoes) {
                    System.out.println(i+")" + " " + o.getSimpleName());
                    i++;
                }
                System.out.println("0) Sair");
                choice = s.nextInt();
                if(choice == 0) System.exit(1);

                Class<? extends IOperation> operacao = operacoes.get(choice-1);

                System.out.println("Operação escolhida: " + operacao.getSimpleName());
                System.out.println("Digite o PRIMEIRO VALOR: ");
                int v1 = s.nextInt();
                System.out.println("Digite o SEGUNDO VALOR: ");
                int v2 = s.nextInt();

                Controller controller = new Controller();

                int response = controller.CalcularValor(operacao,v1,v2);
                System.out.println("O resultado é: " + response);
                System.out.println();

            } catch(IndexOutOfBoundsException e) {
                System.out.println("Opção inválida, digite novamente!");
                s.nextLine();
            } catch(InputMismatchException e) {
                System.out.println("Digite apenas números inteiros!" + e.getMessage());
                s.nextLine();
            }
            catch(Exception e) {
                System.out.println("Há algo de errado! Tente novamente..." + e.getMessage());
            }
        } while(choice != 0);

    }

}
