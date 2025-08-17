package NivelFacil.Condicoes;

public class IfEElse {
    public static void main(String[] args) {
        /*
         * IF e ElSE - Condiçoes
         * else if
         * Objetivo: Passar o ninja de nivel de acordo com o numero de missoes
         * */
        // Ninja naruto
        String nome = "Naruto Uzumaki";
        int idade = 10;
        boolean hokage = false;
        short numeroDeMissoes = 20;
        String rank;

        if (numeroDeMissoes >= 10 && idade > 15) {
            System.out.println("Naruto esta pronto para passar de nível");
        } else {
            System.out.println("Naruto não completou o numero de missões para passar de nível ou nao tem a idade mínima");
        }


        if (numeroDeMissoes >= 10 && idade > 15) {
            System.out.println("Rank: Chunnin");
        } else if (numeroDeMissoes >= 20) {
            System.out.println("Rank: Jounin");
        } else {
            System.out.println("Rank: Gennim");
        }


    }
}