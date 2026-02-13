import java.util.Scanner;

public class UsaPessoa {

    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa("Leticia", 'F', 45);
        Pessoa pessoa2 = new Pessoa("Leandro", 'M', 49);

        System.out.println("O objeto Pessoa1 chama-se " + pessoa1.nome + " é do sexo " + pessoa1.genero + " e tem " + pessoa1.idade + " anos e diz: ");
        pessoa1.falar();

        System.out.println("--------");

        System.out.println("Insira o nome da Pessoa3: ");
        Scanner s = new Scanner(System.in);

        String nome = s.nextLine();
        System.out.println("Insira o genero da Pessoa3: ");
        char genero = s.next().charAt(0);
        System.out.println("Insira a idade da Pessoa3: ");
        int idade = s.nextInt();

        Pessoa pessoa3 = new Pessoa(nome, genero, idade);

        System.out.println("O objeto Pessoa3 chama-se " + pessoa3.nome + " é do sexo " + pessoa3.genero + " e tem " + pessoa3.idade + " anos e diz: ");
        pessoa3.falar();

        System.out.println("--------");
        System.out.println("Insira o nome da Pessoa4: ");
        Scanner b = new Scanner(System.in);

        String nome2 = b.nextLine();
        System.out.println("Insira o genero da Pessoa4: ");
        char genero2 = b.next().charAt(0);
        System.out.println("Insira a idade da Pessoa4: ");
        int idade2 = b.nextInt();

        Pessoa pessoa4 = new Pessoa(nome2, genero2, idade);

        System.out.println("o objeto Pessoa4 chama-se " + pessoa4.nome + " é do sexo " + pessoa4.genero + " e tem " + pessoa4.idade + " anos e diz: ");
    }
}