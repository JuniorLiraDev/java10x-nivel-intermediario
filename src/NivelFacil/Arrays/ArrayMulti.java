package NivelFacil.Arrays;

public class ArrayMulti {
    public static void main(String[] args) {
        String[][] ninjasEAldeias = new String[3][3];

        // linha 1 e todas as colunas
        ninjasEAldeias[0][0] = "Konoha";
        ninjasEAldeias[0][1] = "Naruto Uzumaki";
        ninjasEAldeias[0][2] = "Sasuke Uchiha";

        // linha 2 e todas as colunas
        ninjasEAldeias[1][0] = "Nevoa";
        ninjasEAldeias[1][1] = "Zabuza";
        ninjasEAldeias[1][2] = "SHaku";

        // linha 2 e todas as colunas
        ninjasEAldeias[2][0] = "Deserto";
        ninjasEAldeias[2][1] = "Gaara";
        ninjasEAldeias[2][2] = "Temari";

        // O primeiro laço para as LINHAS

        for (int i = 0; i < ninjasEAldeias.length; i++) {
            System.out.println("Aldeia: " + ninjasEAldeias[i][0]);
            for (int j = 1; j < ninjasEAldeias[i].length; j++) {
                System.out.println("Ninja "  + (j+1) + ":  " + ninjasEAldeias[i][j]);
            }
            System.out.println();
        }



    }
}
