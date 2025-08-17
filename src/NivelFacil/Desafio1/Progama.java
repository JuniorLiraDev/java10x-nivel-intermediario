package NivelFacil.Desafio1;

public class Progama {
    public static void main(String[] args) {
        VilaDaFolha ninja1 = new VilaDaFolha("Naruto Uzumak", 16);
        ninja1.cadastrarMissao("reconhecimento", "C", "em andamento");
        VilaDaFolha ninja2 = new VilaDaFolha("Sasuke Uchiha", 17);
        ninja2.cadastrarMissao("reconhecimento", "C", "em andamento");
        VilaDaFolha ninja3 = new VilaDaFolha("Sakura Haruno", 17);
        ninja3.cadastrarMissao("reconhecimento", "C", "concluido");

        System.out.println("Dados dos Ninjas e Missões: ");
        System.out.println("---------------------------");
        System.out.println(ninja1);
        System.out.println("---------------------------");
        System.out.println(ninja2);
        System.out.println("---------------------------");
        System.out.println(ninja3);


    }
}
