import java.util.Scanner;

public class aula2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String nome;
        int idade;

        System.out.println("Digite seu nome: ");
        nome = leitor.nextLine();
        System.out.println("Digite sua idade: ");
        idade = leitor.nextInt();

        if (idade < 18){
            System.out.println("Você é menor de idade!");
        }

        else if (idade > 120){
            System.out.println();
        }

        else{
            System.out.println("Você é maior de idade!");
        }
    }
}
