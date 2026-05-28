import javax.swing.JOptionPane;
public class Easy4 {
    public static void main(String[] args) {
        int contador = 0; //Contar e mostrar quantos números entre 100 e 200 foram digitados.
        int numero = 1; //Verificar e guardar os valores pro "while" e "if".
        int coconut = 0; //Contar e mostrar quantos números já foram digitados.
        while (numero != 0) { //Enquanto for diferente de zero.
            numero = Integer.parseInt(JOptionPane.showInputDialog("Digite 15 números. Você já digitou " + coconut + " números."));
            coconut++;
            if (numero <= 200 && numero >= 100) {
                contador++;
            }
        }
        if (numero == 0) {
            JOptionPane.showMessageDialog(null, "Você digitou 0. Autodestruição ativada."); //Caso seja digitado o zero, vai encerrar.
            JOptionPane.showMessageDialog(null, "Foram digitados " + contador + " números entre 100 e 200."); //Serão ditos os números.
        }
    }
}