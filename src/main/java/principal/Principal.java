package principal;

import javax.swing.JOptionPane;
import modelo.Restaurante;

/**
 * Classe Principal
 */
public class Principal {

    /**
     * Método estático principal do programa
     *
     * @param args
     */
    public static void main(String args[]) {
        Restaurante restaurante = new Restaurante();
        int op = -1;
        do {
            op = Integer.parseInt(JOptionPane.showInputDialog(
                    "1 - Preencher Restaurante"
                    + "\n2 - Imprimir Restaurante"
                    + "\n9 - Sair"));
            switch (op) {
                case 1:
                    restaurante.leitura();
                    break;
                case 2:
                    restaurante.imprimir();
                    break;
            }
        } while (op != 9);
    }
}
