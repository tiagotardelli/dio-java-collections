package main.java.map.OperacoesBasicas;

import java.util.HashMap;
import java.util.Map;

public class Dicionario {
    private Map<String, String> dicionarioMap;

    public Dicionario() {
        this.dicionarioMap = new HashMap<>();
    }

    public void adicionarPalavra(String palavra,  String definicao){
        this.dicionarioMap.put(palavra, definicao);
    }

    public void removerPalavra(String palavra){
        this.dicionarioMap.remove(palavra);
    }

    public void exibirPalavras(){
        System.out.println(this.dicionarioMap);
    }

    public String pesquisarPorPalavra(String palavra){
        String definicaoPalavra = null;
        if(!this.dicionarioMap.isEmpty()){
            definicaoPalavra = this.dicionarioMap.get(palavra);
        }
        return definicaoPalavra;
    }

    public static void main(String[] args) {
        Dicionario dicionario = new Dicionario();

        dicionario.adicionarPalavra("java", "Linguagem de programação orientada a objetos.");
        dicionario.adicionarPalavra("typescript", "Superset da linguagem JavaScript que adiciona " +
                "tipagem estática.");
        dicionario.adicionarPalavra("kotlin", "Linguagem moderna de programação para a JVM.");

        dicionario.exibirPalavras();

        String definicaoJava = dicionario.pesquisarPorPalavra("java");
        System.out.println("Definição da linguagem 'java': " + definicaoJava);

        String definicaoCSharp = dicionario.pesquisarPorPalavra("csharp");
        System.out.println(definicaoCSharp);

        dicionario.removerPalavra("typescript");
        dicionario.exibirPalavras();
    }
}
