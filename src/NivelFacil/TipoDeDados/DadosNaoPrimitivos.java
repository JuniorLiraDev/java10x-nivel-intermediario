package NivelFacil.TipoDeDados;

public class DadosNaoPrimitivos {
    public static void main(String[] args) {
       String nome = "Naruto Uzumaki";
       String nomeEMCaixaAlta = nome.toUpperCase();
       System.out.println("Esse texto está em CAPSLOCK: " + nomeEMCaixaAlta);
        System.out.println("Esse texto esta normal: " + nome);

        String aldeia = "ALDEIA DA FOLHA";
        String aldeiaEmCaixaBaixa = aldeia.toLowerCase();
        System.out.println("Esse texto esta em caixa baixa: " +aldeiaEmCaixaBaixa);
    }
}
