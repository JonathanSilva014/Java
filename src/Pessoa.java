public class Pessoa {

    String nome;
    char genero;
    int idade;

    public Pessoa(String nome, char genero, int idade) {
        this.nome = nome;
        this.genero = genero;
        this.idade = idade;
    }

    public void falar() {
        System.out.println("Olá Mundo");
    }
}