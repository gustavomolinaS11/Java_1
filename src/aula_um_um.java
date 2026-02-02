import java.util.Scanner;

public class aula_um_um {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = leitor.nextLine();

        System.out.println("Digite sua idade: ");
        int idade = leitor.nextInt();

        System.out.println("Digite sua altura: ");
        float altura = leitor.nextFloat();

        System.out.println("Olá, " + nome + ". Você tem " + idade + "de idade e " + altura + " de altura!");


    }
}
