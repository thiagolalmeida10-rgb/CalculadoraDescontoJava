package Strategy;

public class DescontoVIP implements DescontoStrategy{

    @Override
    public double calcular(double valor){
        return valor * 0.8;
    }
}
