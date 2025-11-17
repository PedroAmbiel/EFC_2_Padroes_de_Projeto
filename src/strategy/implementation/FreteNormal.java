package strategy.implementation;

import strategy.interfaces.CalculoFreteStrategy;

public class FreteNormal implements CalculoFreteStrategy {
    public double calcular(double peso, String cep) {
        return peso * 8.0;
    }
}
