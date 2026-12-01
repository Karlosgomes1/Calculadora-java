package calculadora;

public class Divisao implements Calculavel {
    @Override
    public double calcular(double numero1, double numero2) {
        return numero1 / numero2;
    }
}
