import javax.swing.JOptionPane;
public class For1 {
    public static void main(String[] args) {
        for (int i = 1; i < 10; i++) { //O "for" é simples e limita o contador.
            if (i % 2 != 0) { //O "if" seleciona os ímpares.
                JOptionPane.showMessageDialog(null, "Número: " + i); {
                }
            }
        }
    }
}