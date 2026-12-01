package calculadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        double numero1 = teclado.nextDouble();

        System.out.println("Digite o segundo numero: ");
        double numero2 = teclado.nextDouble();


        // A variável é do tipo Calculável, então pode guardar qualquer operação.
        // O calcular() roda a versão da classe do objeto guardado naquele momento

        Calculavel operacao = new Soma();
        System.out.println("O resultado da Soma é de: " + operacao.calcular(numero1, numero2));

         operacao = new Subtracao();
        System.out.println("O resultado da Subtração é de: " +operacao.calcular(numero1, numero2));

         operacao = new Multiplicacao();
        System.out.println("O resultado da Multiplicação é de: " +operacao.calcular(numero1, numero2));

         operacao = new Divisao();
        System.out.println("O resultado da Divisão é de: " +operacao.calcular(numero1, numero2));




    }
}
