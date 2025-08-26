package main.java.map.Ordenacao;

public class Evento {
    private String nome3;
    private String atracao;

    public Evento(String nome3, String atracao) {
        this.nome3 = nome3;
        this.atracao = atracao;
    }

    public String getNome3() {
        return nome3;
    }

    public String getAtracao() {
        return atracao;
    }

    @Override
    public String toString() {
        return "Evento{" +
                "nome='" + nome3 + '\'' +
                ", atracao='" + atracao + '\'' +
                '}';
    }
}
