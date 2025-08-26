package main.java.set.Ordenacao;

import java.util.Comparator;
import java.util.Objects;

public class Produto implements Comparable<Produto> {
    private long codigo;
    private String nomep;
    private double precop;
    private int quantidadep;

    @Override
    public int compareTo(Produto produto) {
        return nomep.compareToIgnoreCase(produto.getNomep());
    }

    public Produto(long codigo, String nomep, double precop, int quantidadep) {
        this.codigo = codigo;
        this.nomep = nomep;
        this.precop = precop;
        this.quantidadep = quantidadep;
    }

    public long getCodigo() {
        return codigo;
    }

    public String getNomep() {
        return nomep;
    }

    public double getPrecop() {
        return precop;
    }

    public int getQuantidadep() {
        return quantidadep;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Produto produto = (Produto) object;
        return getCodigo() == produto.getCodigo();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getCodigo());
    }

    @Override
    public String toString() {
        return "Produto{" +
                "codigo=" + codigo +
                ", nomep='" + nomep + '\'' +
                ", precop=" + precop +
                ", quantidadep=" + quantidadep +
                '}';
    }
}

class ComparatorPorPreco implements Comparator<Produto> {

    @Override
    public int compare(Produto p1, Produto p2) {
        return Double.compare(p2.getPrecop(), p1.getPrecop());
    }
}