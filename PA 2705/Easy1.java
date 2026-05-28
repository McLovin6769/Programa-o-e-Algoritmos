import javax.swing.JOptionPane;
public class Easy1 {
    public static void main(String[] args) {
        for (int i = 75; i < 197; i++) { //O "for" vai de 75 até 196.
            if (i % 2 != 0) { //O "if" verifica se o número é ímpar.
                System.out.println("Número: " + i);
            }
        }
    }
}