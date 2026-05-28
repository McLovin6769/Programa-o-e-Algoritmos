import javax.swing.JOptionPane;

public class For2 {
    public static void main(String[] args) {
        int contador; //Guarda quantas vezes o loop já rodou.
        int numero;   //Guarda o número que o usuário digitou.
        int quadrado; //Guarda o resultado do cálculo do quadrado.
        for (contador = 1; contador <= 5; contador++) { // O loop vai rodar de 1 até 5.
            numero = Integer.parseInt(JOptionPane.showInputDialog("Digite o " + contador + "º número de 5:"));
            quadrado = numero * numero;
            JOptionPane.showMessageDialog(null, "O quadrado de " + numero + " é igual a " + quadrado + ".");
            }
        }
    }