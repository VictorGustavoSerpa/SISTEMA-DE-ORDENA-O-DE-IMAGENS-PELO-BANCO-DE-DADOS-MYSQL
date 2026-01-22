package APS.MODEL;

public class Imagem {
    private long id;
    private long codigoImagem;
    private String nome;
    private long tamanho;
    private byte[] dadosImagem; 

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public byte[] getDadosImagem() {
        return dadosImagem;
    }

    public void setDadosImagem(byte[] dadosImagem) {
        this.dadosImagem = dadosImagem;
    }

    public
    long getId() {
        return id;
    }

    public
    long getTamanho() {
        return tamanho;
    }

    public
    void setId(long id) {
        this.id = id;
    }

    public
    void setTamanho(long tamanho) {
        this.tamanho = tamanho;
    }

    public
    long getCodigoImagem() {
        return codigoImagem;
    }

    public
    void setCodigoImagem(long codigo_imagem) {
        this.codigoImagem = codigo_imagem;
    }

}