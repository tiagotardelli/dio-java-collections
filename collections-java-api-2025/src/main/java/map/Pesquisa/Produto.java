package main.java.map.Pesquisa;

public class Produto {
    private String nome2;
    private double preco2;
    private int quantidade2;

    public Produto(String nome, double preco, int quantidade) {
        this.nome2 = nome;
        this.preco2 = preco;
        this.quantidade2 = quantidade;
    }

    public String getNome2() {
        return nome2;
    }

    public double getPreco2() {
        return preco2;
    }

    public int getQuantidade2() {
        return quantidade2;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "nome2='" + nome2 + '\'' +
                ", preco2=" + preco2 +
                ", quantidade2=" + quantidade2 +
                '}';
    }
}
