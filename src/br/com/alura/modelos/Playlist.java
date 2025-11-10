package br.com.alura.modelos;

public class Playlist extends Audio {
    private String nomeDaLista;
    private String autor;
    private int tamanhoEmMinutos;

    public String getNomeDaLista() {
        return nomeDaLista;
    }

    public void setNomeDaLista(String nomeDaLista) {
        this.nomeDaLista = nomeDaLista;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getTamanhoEmMinutos() {
        return tamanhoEmMinutos;
    }

    public void setTamanhoEmMinutos(int tamanhoEmMinutos) {
        this.tamanhoEmMinutos = tamanhoEmMinutos;
    }

    @Override
    public int getClassificacao() {
        if (this.getTotalReproducoes() > 900000) {
            return 10;
        } else {
            return 8;
        }
    }
}
