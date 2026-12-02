import java.awt.event.*;
import javax.swing.*;
import java.awt.*;

public class Baskara extends JFrame {

    public Baskara() {
        super("Calculadora de Notas");

        setSize(500, 350);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel valA = new JLabel("Digite o valor de a:");
        valA.setBounds(10, 20, 150, 25);
        add(valA);

        JTextField texto1 = new JTextField();
        texto1.setBounds(160, 20, 150, 25);
        add(texto1);

        JLabel valB = new JLabel("Digite o valor de b:");
        valB.setBounds(10, 60, 150, 25);
        add(valB);

        JTextField texto2 = new JTextField();
        texto2.setBounds(160, 60, 150, 25);
        add(texto2);

        JLabel valC = new JLabel("Digite o valor de c:");
        valC.setBounds(10, 100, 150, 25);
        add(valC);

        JTextField texto3 = new JTextField();
        texto3.setBounds(160, 100, 150, 25);
        add(texto3);

        JButton botao = new JButton("Calcular");
        botao.setBounds(160, 200, 150, 30);
        add(botao);

        JLabel resultado1 = new JLabel("Resultado de x¹:");
        resultado1.setBounds(160, 250, 200, 25);
        add(resultado1);

        JLabel resultado2 = new JLabel("Resultado de x²:");
        resultado2.setBounds(160, 250, 200, 25);
        add(resultado2);


        botao.addActionListener(e ->  {
            double n1 = Double.parseDouble(a.getText());
            double n2 = Double.parseDouble(b.getText());
            double n3 = Double.parseDouble(c.getText());
            double x1 = (-text);
            resultado1.setText("x¹: "+x1);
            resultado2.setText("x²: "+x2);
        });
        setVisible(true);
    }
    public static void main(String[] args) {
        MinhaJanela app = new MinhaJanela();
    }
}
