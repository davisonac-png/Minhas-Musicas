package br.com.minhasmusicas.calculos;

public class CalculadoraDeTempo {

    private int tempoTotal = 0;

    public void inclui() {
        this.tempoTotal += tempoTotal;
    }

    public int getTempoTotal() {
        return tempoTotal;
    }
}
