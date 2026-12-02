import java.awt.event.*;
import javax.swing.*;
import java.awt.*;

public class MinhaJanela extends JFrame {

    public MinhaJanela() {
        super("Calculadora de Notas");

        setSize(500, 350);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel Nota1 = new JLabel("Digite sua 1ª nota:");
        Nota1.setBounds(10, 20, 150, 25);
        add(Nota1);

        JTextField texto1 = new JTextField();
        texto1.setBounds(160, 20, 150, 25);
        add(texto1);

        JLabel Nota2 = new JLabel("Digite sua 2ª nota:");
        Nota2.setBounds(10, 60, 150, 25);
        add(Nota2);

        JTextField texto2 = new JTextField();
        texto2.setBounds(160, 60, 150, 25);
        add(texto2);

        JLabel Nota3 = new JLabel("Digite sua 3ª nota:");
        Nota3.setBounds(10, 100, 150, 25);
        add(Nota3);

        JTextField texto3 = new JTextField();
        texto3.setBounds(160, 100, 150, 25);
        add(texto3);

        JLabel Nota4 = new JLabel("Digite sua 4ª nota:");
        Nota4.setBounds(10, 140, 150, 25);
        add(Nota4);

        JTextField texto4 = new JTextField();
        texto4.setBounds(160, 140, 150, 25);
        add(texto4);

        JButton botao = new JButton("Calcular média");
        botao.setBounds(160, 200, 150, 30);
        add(botao);

        JLabel resultado = new JLabel("Média:");
        resultado.setBounds(160, 250, 200, 25);
        add(resultado);

        botao.addActionListener(e ->  {
                double n1 = Double.parseDouble(texto1.getText());
                double n2 = Double.parseDouble(texto2.getText());
                double n3 = Double.parseDouble(texto3.getText());
                double n4 = Double.parseDouble(texto4.getText());
                double media = (n1 + n2 + n3 + n4) / 4;
                resultado.setText("Média: " + media);
        });
        setVisible(true);
    }
            public static void main(String[] args) {
                MinhaJanela app = new MinhaJanela();
            }
}