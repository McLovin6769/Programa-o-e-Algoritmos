import javax.swing.JOptionPane;
public class Repeat1 {
    public static void main(String[] args) {
        int numero;
        int soma = 0; //Vai guardar a soma total.
        JOptionPane.showMessageDialog(null, "Digite números para somar e 0 para parar.");
        while (true) {
            String entrada = JOptionPane.showInputDialog("Digite um número (0 para parar):");
            numero = Integer.parseInt(entrada);
            if (numero == 0) {
                break;   //Encerra o loop.
            }
            soma = soma + numero;   // ou soma += numero;
            JOptionPane.showMessageDialog(null, "Soma final: " + soma);
        }
    }
}