import javax.swing.JOptionPane;
public class For3 {
    public static void main(String[] args) {
        int numero = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite um número inteiro de 3 casas decimais."));
        int centena = numero/100;
        for (int i = 0; i < 1; i++) {
            if (numero % 2 == 0) {
                JOptionPane.showMessageDialog(null, "O número da centena + é ímpar.");
            } else {
                JOptionPane.showMessageDialog(null, "O número da centena + é par.");
            }
        }
    }
}