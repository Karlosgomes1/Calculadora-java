package calculadora;

public class Multiplicacao implements Calculavel{
    @Override
    public double calcular(double numero1, double numero2) {
        return numero1 * numero2;
    }
}
