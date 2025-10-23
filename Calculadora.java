import java.util.Scanner;

public class Calculadora {

    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.println("digite a primeira nota:");
        double nota1 = sc.nextDouble();

        System.out.println("digite  a segunda nota:");
        double nota2 = sc.nextDouble();

        sc.close();

        double media = (nota1 + nota2 ) / 2;

        System.out.printf("Média das notas = %2f\n", media);
    }
}