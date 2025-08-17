package NivelFacil.Desafio1;

public class VilaDaFolha {
    String nome;
    int idade;
    String missao;
    String nivelDeDificuldade;
    String status;

    public VilaDaFolha (String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    public void cadastrarMissao(String missao, String nivelDeDificuldade, String status) {
        this.missao = missao;
        this.nivelDeDificuldade = nivelDeDificuldade;
        this.status = status;
    }
    //Sobrescrevendo o metodo toString()

    @Override
    public String toString(){
        return "Nome: " + nome
                + "\nIdade: " + idade
                + "\nMissão: " +  missao
                + "\nNivel: " + nivelDeDificuldade
                + "\nStatus: " + status;
    }

}
