package model;

import Strategy.DescontoStrategy;

public class Pedido {

    private DescontoStrategy strategy;

    public void setStrategy(DescontoStrategy strategy){
        this.strategy = strategy;
    }

    public double calcular(double valor){
        return strategy.calcular(valor);
    }
}
