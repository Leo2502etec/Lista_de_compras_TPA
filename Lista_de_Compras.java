package com.mycompany.lista_de_compras;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Lista_de_Compras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> lista = new ArrayList<>();
        int opcao = 0;

        do {
            System.out.println("Escolha a opção desejada");
            System.out.println("1 - Adicionar um item à lista");
            System.out.println("2 - Visualizar lista");
            System.out.println("3 - Alterar um item da lista");
            System.out.println("4 - Deletar um item da lista");
            System.out.println("5 - Deletar a lista inteira");
            System.out.println("6 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    String continuar = "sim";
                    while (continuar.equalsIgnoreCase("sim")) {
                        System.out.print("Digite o item a ser adicionado à lista: ");
                        String item = sc.next();
                        lista.add(item);
                        System.out.print("Deseja adicionar outro? (sim/não): ");
                        continuar = sc.next();
                    }
                    break;

                case 2:
                    System.out.println("Lista Atualizada");
                    if (lista.isEmpty()) {
                        System.out.println("(vazia)");
                    } else {
                        Collections.sort(lista);
                        for (int i = 0; i < lista.size(); i++) {
                            System.out.println((i + 1) + ". " + lista.get(i));
                        }
                    }
                    break;

                case 3:
                    if (lista.isEmpty()) {
                        System.out.println("A lista está vazia.");
                    } else {
                        System.out.print("Digite a posição (1 a " + lista.size() + "): ");
                        int pos = sc.nextInt();
                        if (pos >= 1 && pos <= lista.size()) {
                            System.out.print("Novo texto: ");
                            String novo = sc.next();
                            lista.set(pos - 1, novo);
                            System.out.println("Item alterado!");
                        } else {
                            System.out.println("Posição inválida.");
                        }
                    }
                    break;

                case 4:
                    if (lista.isEmpty()) {
                        System.out.println("A lista está vazia.");
                    } else {
                        System.out.print("Digite a posição (1 a " + lista.size() + "): ");
                        int pos = sc.nextInt();
                        if (pos >= 1 && pos <= lista.size()) {
                            lista.remove(pos - 1);
                            System.out.println("Item removido!");
                        } else {
                            System.out.println("Posição inválida.");
                        }
                    }
                    break;

                case 5:
                    System.out.print("Deletar lista inteira? (sim/não): ");
                    String conf = sc.next();
                    if (conf.equalsIgnoreCase("s")) {
                        lista.clear();
                        System.out.println("Lista apagada.");
                    }
                    break;

                case 6:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
            System.out.println();
        } while (opcao != 6);
    }
}
