package main.java.map.Ordenacao;

import java.util.Comparator;
import java.util.Map;

public class Livro {
    private String titulo1;
    private String autor1;
    private double preco1;

    public Livro(String titulo, String autor, double preco) {
        this.titulo1 = titulo;
        this.autor1 = autor;
        this.preco1 = preco;
    }

    public String getTitulo1() {
        return titulo1;
    }

    public String getAutor1() {
        return autor1;
    }

    public double getPreco1() {
        return preco1;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "titulo='" + titulo1 + '\'' +
                ", autor='" + autor1 + '\'' +
                ", preco=" + preco1 +
                '}';
    }
}

class ComparatorPorPreco implements Comparator<Map.Entry<String, Livro>> {
    @Override
    public int compare(Map.Entry<String, Livro> l1, Map.Entry<String, Livro> l2) {
        return Double.compare(l1.getValue().getPreco1(), l2.getValue().getPreco1());
    }
}

class ComparatorPorAutor implements Comparator<Map.Entry<String, Livro>> {
    @Override
    public int compare(Map.Entry<String, Livro> l1, Map.Entry<String, Livro> l2) {
        return l1.getValue().getAutor1().compareTo(l2.getValue().getAutor1());
    }
}