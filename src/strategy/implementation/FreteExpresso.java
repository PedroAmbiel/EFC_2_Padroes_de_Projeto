package strategy.implementation;

import strategy.interfaces.CalculoFreteStrategy;

public class FreteExpresso implements CalculoFreteStrategy {
    public double calcular(double peso, String cep) {
        return peso * 15.0;
    }
}
