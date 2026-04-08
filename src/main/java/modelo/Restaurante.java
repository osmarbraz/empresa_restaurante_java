package modelo;

import javax.swing.JOptionPane;

/**
 * Classe Restaurante.
 *
 * @see Empresa
 */
public class Restaurante extends Empresa {

    private String tipoComida;
    private double precoMedio;

    /**
     * Construtor sem argumntos.
     */
    public Restaurante() {
        this("", "", "", "", "", "", "", 0);
    }

    /**
     * Construtor com argumentos.
     *
     * @param nome String
     * @param endereco String
     * @param cidade String
     * @param estado String
     * @param cep String
     * @param fone String
     * @param tipoComida String
     * @param precoMedio double
     */
    public Restaurante(String nome, String endereco, String cidade, String estado, String cep, String fone, String tipoComida, double precoMedio) {
        super(nome, endereco, cidade, estado, cep, fone);
        setTipoComida(tipoComida);
        setPrecoMedio(precoMedio);
    }

    /**
     * Modificador do tipo da comida.
     *
     * @param tipoComida String
     */
    public void setTipoComida(String tipoComida) {
        this.tipoComida = tipoComida;
    }

    /**
     * Modificador do preco médio;
     *
     * @param precoMedio double
     */
    public void setPrecoMedio(double precoMedio) {
        this.precoMedio = precoMedio;
    }

    /**
     * Recuperador do tipo da comida.
     *
     * @return String com o Tipo de Comida do Restaurante
     */
    public String getTipoComida() {
        return tipoComida;
    }

    /**
     * Recuperador do preco médio.
     *
     * @return double com o Preco Medio dos pratos do Restaurante
     */
    public double getPrecoMedio() {
        return precoMedio;
    }

    /**
     * Pede ao usuario os dados da empresa.
     */
    @Override
    public void leitura() {
        super.leitura();
        setTipoComida(JOptionPane.showInputDialog("Tipo de Comida:"));
        setPrecoMedio(Double.parseDouble(JOptionPane.showInputDialog("Preco Medio(R$):")));
    }

    /**
     * Mostra na tela os dados da empresa.
     */
    @Override
    public void imprimir() {
        JOptionPane.showMessageDialog(null, paraString());
    }

    /**
     * Recuperador dos dados da empresa.
     *
     * @return String
     */
    @Override
    public String paraString() {
        return (super.paraString()
                + "\nTipo de Comida: " + getTipoComida()
                + "\nPreco Medio: " + getPrecoMedio());
    }
}
