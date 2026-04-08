package modelo;

import javax.swing.JOptionPane;

/**
 * Classe Empresa.
 */
public class Empresa {

    private String nome;
    private String endereco;
    private String cidade;
    private String estado;
    private String cep;
    private String fone;

    /**
     * cnostrutor sem argumentos.
     */
    public Empresa() {
        this("", "", "", "", "", "");
    }

    /**
     * cnostrutor com argumentos.
     *
     * @param nome String
     * @param endereco String
     * @param cidade String
     * @param estado String
     * @param cep String
     * @param fone String
     */
    public Empresa(String nome, String endereco, String cidade, String estado, String cep, String fone) {
        setNome(nome);
        setEndereco(endereco);
        setCidade(cidade);
        setEstado(estado);
        setCep(cep);
        setFone(fone);
    }

    /**
     * Modificador do nome.
     *
     * @param nome String
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Modificador do endereco.
     *
     * @param endereco String
     */
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    /**
     * Modificador da cidade.
     *
     * @param cidade String
     */
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    /**
     * Modificador do estado.
     *
     * @param estado String
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Modificador do cep.
     *
     * @param cep String
     */
    public void setCep(String cep) {
        this.cep = cep;
    }

    /**
     * Modificador do fone.
     *
     * @param fone String
     */
    public void setFone(String fone) {
        this.fone = fone;
    }

    /**
     * Recuperador do nome.
     *
     * @return String com o nome da Empresa
     */
    public String getNome() {
        return nome;
    }

    /**
     * Recuperador do endereco.
     *
     * @return String com o endereco da Empresa
     */
    public String getEndereco() {
        return endereco;
    }

    /**
     * Recuperador da cidade.
     *
     * @return String com a cidade da Empresa
     */
    public String getCidade() {
        return cidade;
    }

    /**
     * Recuperador do estado.
     *
     * @return String com o estado da Empresa
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Recuperador do cep.
     *
     * @return String com o cep da Empresa
     */
    public String getCep() {
        return cep;
    }

    /**
     * Recuperador do fone.
     *
     * @return String com o telefone da Empresa
     */
    public String getFone() {
        return fone;
    }

    /**
     * Pede ao usuario os dados da empresa.
     */
    public void leitura() {
        setNome(JOptionPane.showInputDialog("Nome:"));
        setEndereco(JOptionPane.showInputDialog("Endereco:"));
        setCidade(JOptionPane.showInputDialog("Cidade:"));
        setEstado(JOptionPane.showInputDialog("Estado:"));
        setCep(JOptionPane.showInputDialog("Cep:"));
        setFone(JOptionPane.showInputDialog("Fone:"));
    }

    /**
     * Mostra na tela os dados da empresa.
     */
    public void imprimir() {
        JOptionPane.showMessageDialog(null, paraString());
    }

    /**
     * Recuperador dos dados da empresa.
     *
     * @return String
     */
    public String paraString() {
        return ("Nome: " + getNome() + "\nEndereco: " + getEndereco() + "\nCidade: " + getCidade()
                + "\nEstado: " + getEstado() + "\nCep: " + getCep() + "\nFone: " + getFone());
    }

}
