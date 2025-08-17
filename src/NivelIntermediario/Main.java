package NivelIntermediario;

public class Main {
    public static void main(String[] args) {
        /*JAVA POO
        * classe
        * objeto
        * */

        // criar ninja Sasuke Uchiha - Sasuke é um objeto

        /* antes de criar a classe Uchiha
        Ninja Sasuke = new Ninja();
        Sasuke.nome = "Sasuke Uchiha";
        Sasuke.aldeia = "Aldeia da Folha";
        Sasuke.idade = 18;
         */

        Uchiha Sasuke = new Uchiha();
        Sasuke.nome = "Sasuke Uchiha";
        Sasuke.aldeia = "Aldeia da Folha";
        Sasuke.idade = 18;
        Sasuke.SharinganAtivado();

        //Aplicando métodos aos meus objetos
        //Sasuke.SharinganAtivado();
        //String chamandoMetodo = Sasuke.euSouUmNinja();
        //System.out.println(chamandoMetodo);

        int quantoTempoFalta = Sasuke.anosParaSeTornarHokage(70);
        System.out.println("Você tem: " + Sasuke.idade + " anos entao faltam no mínimo: " + quantoTempoFalta + " anos para você se tornar Hokage");


        // criar ninja Naruto Uzumaki - Naruto Uzumaki

        Uzumaki Naruto = new Uzumaki();
        Naruto.nome = "Naruto Uzumaki";
        Naruto.aldeia = "Aldeia da Folha";
        Naruto.idade = 17;
        Naruto.modoSabioAtivado();

        // criar ninja Sakura Haruno - Sakura Haruno

        Haruno Sakura = new Haruno();
        Sakura.nome = "Sakura Haruno";
        Sakura.aldeia = "Aldeia da Folha";
        Sakura.idade = 18;
        Sakura.ativarCura();

        Hyuga Hinata = new Hyuga();
        Hinata.nome = "Hinata Hyuga";
        Hinata.aldeia = "Aldeia da Folha";
        Hinata.idade = 16;
        Hinata.ativarByakugan();

    }
}
