package main.java.set.OperacoesBasicas;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class ConjuntoPalavrasUnicas {
    private Set<String> conjuntoPalavrasUnicas;

    public ConjuntoPalavrasUnicas() {
        this.conjuntoPalavrasUnicas = new HashSet<>();
    }

    public void adicionarPalavra(String palavra) {
        this.conjuntoPalavrasUnicas.add(palavra);
    }

    public void removerPalavra(String palavra) {
        this.conjuntoPalavrasUnicas.remove(palavra);
    }

    public void verificarPalavra(String palavra) {
        if (this.conjuntoPalavrasUnicas.contains(palavra)) {
            System.out.println("A palavra " + palavra + " existe no Set");
        } else {
            System.out.println("A palavra " + palavra + " não existe no Set");
        }
    }

    public void exibirPalavrasUnicas() {
        System.out.println(conjuntoPalavrasUnicas);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        ConjuntoPalavrasUnicas that = (ConjuntoPalavrasUnicas) object;
        return Objects.equals(conjuntoPalavrasUnicas, that.conjuntoPalavrasUnicas);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(conjuntoPalavrasUnicas);
    }

    public static void main(String[] args) {
        ConjuntoPalavrasUnicas palavras = new ConjuntoPalavrasUnicas();
        palavras.adicionarPalavra("abacaxi");
        palavras.adicionarPalavra("abacaxi");
        palavras.adicionarPalavra("maça");
        palavras.adicionarPalavra("pera");
        palavras.adicionarPalavra("uva");

        palavras.exibirPalavrasUnicas();

        palavras.verificarPalavra("abacaxi");

        palavras.removerPalavra("abacaxi");

        palavras.exibirPalavrasUnicas();




    }
}
