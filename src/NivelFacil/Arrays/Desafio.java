package NivelFacil.Arrays;

import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner recebeDados = new Scanner(System.in);

        int opcaoEscolhida = 0;
        String[] nomeDoNinja = new String[10];

        int contador = 0;

        while (opcaoEscolhida != 3) {
            System.out.println("\n===== Menu Ninja =====");
            System.out.println("1. Cadastrar Ninja");
            System.out.println("2. Listar Ninjas");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");

            opcaoEscolhida = recebeDados.nextInt();
            recebeDados.nextLine();

            switch (opcaoEscolhida){
                case 1:
                    System.out.println("Informe o nome do ninja: ");
                    nomeDoNinja[contador] = recebeDados.nextLine();
                    contador++;
                    break;
                case 2:
                    System.out.println("Lista de ninjas: ");
                    System.out.println("\n==========================================");
                    for (int i = 0; i < contador; i++) {
                        System.out.println((i+1) + " " + nomeDoNinja[i]);
                    }
                    System.out.println("Quantidade de nijas cadastrados: " + contador);
                    break;
                case 3:
                    System.out.println("Saindo da aplicação");
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            }
        }
        recebeDados.close();
    }
}
