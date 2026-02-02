import java.util.Scanner;

public class aula_um {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        System.out.println("Olá, mundo!");

        System.out.println("Teste de texto");

        System.out.println("Digite seu nome completo: ");
                String nomeCompleto = leitor.nextLine();

        System.out.println("Seu nome é: "+nomeCompleto);
    }
}
