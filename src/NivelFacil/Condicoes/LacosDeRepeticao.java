package NivelFacil.Condicoes;

public class LacosDeRepeticao {
    public static void main(String[] args) {
        // WHILE, FOR, DO WHILE

        //WHILE
        //while (condição){Tudo aqui vai acontecer}

        int numeroDeClones = 0; // para nao ficar infinito tem que fazer o contador
        int  numeroMaximoDeClones = 40;

        while (numeroDeClones < numeroMaximoDeClones){
            numeroDeClones++;
            System.out.println("O Naruto fez um clone das sombras " + numeroDeClones);

        }
        System.out.println("Numero de clones criados foi: " + numeroDeClones);

        for (int i = 0; i <= numeroMaximoDeClones ; i++) {
            System.out.println("O Naruto fez um clone das sombras " + i);
        }

    }
}
