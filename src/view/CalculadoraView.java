package view;

import Strategy.DescontoNormal;
import Strategy.DescontoPremium;
import Strategy.DescontoVIP;
import model.Pedido;

import javax.swing.*;
import java.awt.*;

public class CalculadoraView extends JFrame {

    private JTextField txtValor;
    private JComboBox<String> comboCliente;
    private JLabel lblResultado;

    public CalculadoraView(){
        setTitle("Calculadora de Desconto");
        setSize(300, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(5,1,10,10));

        txtValor = new JTextField();
        comboCliente = new JComboBox<>(new String[]{"Normal","VIP","Premium"});

        JButton btnCalcular = new JButton("Calcular");

        lblResultado = new JLabel("Resultado", SwingConstants.CENTER);

        add(new JLabel("Valor do Pedido: ", SwingConstants.CENTER));

        add(txtValor);
        add(comboCliente);
        add(btnCalcular);
        add(lblResultado);

        Pedido pedido = new Pedido();

        btnCalcular.addActionListener(e ->{
            double valor = Double.parseDouble(txtValor.getText());
            String tipo = comboCliente.getSelectedItem().toString();

            switch (tipo){
                case "VIP":
                    pedido.setStrategy(new DescontoVIP());
                    break;
                case "Premium":
                    pedido.setStrategy(new DescontoPremium());
                    break;
                default:
                    pedido.setStrategy(new DescontoNormal());
            }

            double total = pedido.calcular(valor);
            lblResultado.setText("Total: R$ " + total);
        });
    }
}
