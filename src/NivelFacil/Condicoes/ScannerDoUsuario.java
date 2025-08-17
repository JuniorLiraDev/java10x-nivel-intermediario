package NivelFacil.Condicoes;

import java.util.Scanner;

public class ScannerDoUsuario {
    public static void main(String[] args){

        /*
        * Scanner = =e um jeito de trazer o usuario para dentro da aplicação
        * Objetivo: o usuário vai criar um ninja e vamos validar os dados
        * */

        //Abrir Scanner
        Scanner caixaDeTexto = new Scanner(System.in);

        //Receber o nome do ninja
        System.out.println("Escreva aqui o nome do ninja: ");
        String nomeDoNinja= caixaDeTexto.nextLine();
        System.out.println("O nome do ninja é : " + nomeDoNinja);

        //Receber a idade do ninja
        System.out.println("Escreva a idade do ninja: ");
        int idadeDoNinja= caixaDeTexto.nextInt();
        System.out.println("A idade do ninja é : " + idadeDoNinja);
    // fechar sempre o Scanner
        caixaDeTexto.close();
    }
}
