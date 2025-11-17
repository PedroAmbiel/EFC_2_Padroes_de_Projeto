package strategy.implementation;

import strategy.interfaces.CalculoFreteStrategy;

public class FreteEconomico implements CalculoFreteStrategy {
    public double calcular(double peso, String cep) {
        return peso * 5.0;
    }
}
