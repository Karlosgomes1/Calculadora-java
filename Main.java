package calculadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        double numero1 = teclado.nextDouble();

        System.out.println("Digite o segundo numero: ");
        double numero2 = teclado.nextDouble();



        Soma somatoria = new Soma ();

        System.out.println("Resultado da soma é de "+ somatoria.calcular(numero1, numero2));


    }
}
