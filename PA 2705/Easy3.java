import javax.swing.JOptionPane;
public class Easy3 {
    public static void main(String[] args) {
        int numero=0; //Guarda os números digitados pelo usuário.
        int contador=0; //Guarda os números maiores que 30.
        for (numero=0; numero<= 15; numero++) {
            int i= Integer.parseInt(JOptionPane.showInputDialog(null,"Digite 15 números. Você já digitou "+numero+" números."));
            if(i>30){ //Vai funcionar se os números forem maiores que 30.
                contador++;
            }
            if (numero== 15) { //Vai funcionar se 15 números forem digitados.
                JOptionPane.showMessageDialog(null,"Dos 15 números digitados, "+contador+" são maiores que 30.");
            }
        }
    }
}