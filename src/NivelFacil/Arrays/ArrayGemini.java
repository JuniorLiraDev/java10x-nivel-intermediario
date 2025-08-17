package NivelFacil.Arrays;

import java.util.Scanner;

public class ArrayGemini {
    public static void main(String[] args) {

        Scanner caixaDeTexto = new Scanner(System.in);
        int[] testeArray = new int[5];

        for (int i = 0; i < testeArray.length; i++) {
            System.out.println("Informe um numero: ");
            testeArray[i] = caixaDeTexto.nextInt();
            //System.out.println("Os numero digitado é: " + testeArray[i]);
        }

        for (int i = 0; i < testeArray.length; i++) {
           System.out.println("O "  + (i + 1) + " numero digitado é: " + testeArray[i]);
        }

    }
}
