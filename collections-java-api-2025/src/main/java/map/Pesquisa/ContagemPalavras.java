package main.java.map.Pesquisa;

import java.util.HashMap;
import java.util.Map;

public class ContagemPalavras {
    private Map<String,Integer> palavrasMap;

    public ContagemPalavras(){
        this.palavrasMap = new HashMap<>();
    }

    public void adicionarPalavra(String palavra, Integer contagem){
        this.palavrasMap.put(palavra, contagem);
    }

    public void removerPalavra(String palavra){
        if(!palavrasMap.isEmpty()){
            this.palavrasMap.remove(palavra);
        }
    }

    public int exibirContagemPalavras(){
        int contagemTotal = 0;
        for(int contagem : this.palavrasMap.values()){
            contagemTotal += contagem;
        }
        return contagemTotal;
    }

    public String encontrarPalavraMaisFrequente(){
      String palavraMaisFrequente = null;
      int maiorFrequencia = 0;
        for(Map.Entry<String, Integer> entry : this.palavrasMap.entrySet()){
            if (entry.getValue() > maiorFrequencia){
                maiorFrequencia = entry.getValue();
                palavraMaisFrequente = entry.getKey();
            }
        }
        return palavraMaisFrequente;
    }

    public static void main(String[] args) {
        ContagemPalavras contagem = new ContagemPalavras();
        contagem.exibirContagemPalavras();

        contagem.adicionarPalavra("Arquiteto", 2);
        contagem.adicionarPalavra("Sol", 1);
        contagem.adicionarPalavra("Janela", 4);

        System.out.println("Existem " + contagem.exibirContagemPalavras() + " palavras.");

        String palavraMaisFrequente = contagem.encontrarPalavraMaisFrequente();
        System.out.println("A palavra mais frequente é: " + palavraMaisFrequente);
    }
}
