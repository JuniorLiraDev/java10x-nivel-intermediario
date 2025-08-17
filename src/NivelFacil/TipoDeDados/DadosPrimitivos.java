package NivelFacil.TipoDeDados;

public class DadosPrimitivos {
    public static void main(String[] args) {
        /*
        * Dados primitivos - int, double, float, char, boolean, short.
        * Objetivo da aula: criar um ninja - Naruto -        *
        * */

        int idade = 16; // valor maximo int:  2 147 483 647
        double altura = 1.65;
        char inicial = 'N';
        boolean vivoOuMorto = true;
        Long saldoBancario = 999999L; // valor maximo int:  9,223,372,036,854,775,807

        System.out.println(idade);
        System.out.println(saldoBancario);
        System.out.println(altura);
        System.out.println("Saldo bancario é = " + saldoBancario);
        System.out.println("Minha idade é: " + idade);
    }
}
