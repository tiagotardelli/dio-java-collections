package main.java.map.Ordenacao;

import java.util.*;

public class LivrariaOnline {
    private Map<String,Livro> livrosMap;

    public LivrariaOnline(){
        livrosMap = new HashMap<>();
    }

    public void adicionarLivro (String link, String titulo, String autor, double preco){
        livrosMap.put(link, new Livro(titulo,autor,preco));
    }

    public void removerLivro(String titulo) {
        List<String> chavesRemover = new ArrayList<>();
        for (Map.Entry<String, Livro> entry : livrosMap.entrySet()) {
            if(entry.getValue().getTitulo1().equals(titulo)){
                chavesRemover.add(entry.getKey());
            }
        }
        for (String chave : chavesRemover) {
            livrosMap.remove(chave);
        }
    }

    public Map<String,Livro> exibirLivrosOrdenadosPorPreco (){
        List<Map.Entry<String, Livro>> livrosParaOrdenarPorPreco = new ArrayList<>(livrosMap.entrySet());

        Collections.sort(livrosParaOrdenarPorPreco, new ComparatorPorPreco());

        Map<String, Livro> livrosOrdenadosPorPreco = new LinkedHashMap<>();

        for (Map.Entry<String, Livro> entry : livrosParaOrdenarPorPreco) {
            livrosOrdenadosPorPreco.put(entry.getKey(), entry.getValue());
        }
        return livrosOrdenadosPorPreco;
    }

    public Map<String, Livro> exibirLivrosOrdenadosPorAutor (){
        List<Map.Entry<String, Livro>> livrosParaOrdenarPorAutor = new ArrayList<>(livrosMap.entrySet());

        Collections.sort(livrosParaOrdenarPorAutor, new ComparatorPorAutor());

        Map<String, Livro> livrosOrdenadosPorAutor = new LinkedHashMap<>();

        for (Map.Entry<String, Livro> entry : livrosParaOrdenarPorAutor) {
            livrosOrdenadosPorAutor.put(entry.getKey(), entry.getValue());
        }
        return livrosOrdenadosPorAutor;
    }

    public Map<String, Livro>  pesquisarLivrosPorAutor (String autor){
        Map<String, Livro> livrosPorAutor = new LinkedHashMap<>();
        for (Map.Entry<String, Livro> entry : livrosMap.entrySet()) {
            Livro livro = entry.getValue();
            if (livro.getAutor1().equals(autor)){
                livrosPorAutor.put(entry.getKey(), livro);
            }
        }
        return livrosPorAutor;
    }

    public List<Livro> obterLivroMaisCaro(){
        List<Livro> livrosMaisCaro = new ArrayList<>();
        double precoMaisAlto = Double.MIN_VALUE;
        if (!livrosMap.isEmpty()){
            for (Livro livro : livrosMap.values()) {
                if (livro.getPreco1() > precoMaisAlto){
                    precoMaisAlto = livro.getPreco1();
                }
            }
        } else {
            throw new NoSuchElementException("A livraria está vazia!");
        }

        for(Map.Entry<String, Livro> entry : livrosMap.entrySet()){
            if(entry.getValue().getPreco1() == precoMaisAlto){
                Livro livroComPrecoMaisAlto = livrosMap.get(entry.getKey());
                livrosMaisCaro.add(livroComPrecoMaisAlto);
            }
        }
        return livrosMaisCaro;
    }

    public List<Livro> obterLivroMaisBarato() {
        List<Livro> livrosMaisBarato = new ArrayList<>();
        double precoMaisBaixo =  Double.MAX_VALUE;

        if(!livrosMap.isEmpty()){
            for (Livro livro : livrosMap.values()) {
                if (livro.getPreco1() < precoMaisBaixo){
                    precoMaisBaixo = livro.getPreco1();
                }
            }
        } else {
            throw new NoSuchElementException("A livraria está vazia!");
        }

        for(Map.Entry<String, Livro> entry : livrosMap.entrySet()){
            if(entry.getValue().getPreco1() == precoMaisBaixo){
                Livro livroComPrecoBaixo = livrosMap.get(entry.getKey());
                livrosMaisBarato.add(livroComPrecoBaixo);
            }
        }
        return livrosMaisBarato;
    }

    public static void main(String[] args) {
        LivrariaOnline livrariaOnline = new LivrariaOnline();

        livrariaOnline.adicionarLivro("https://amzn.to/3EclT8Z",
                "1984", "George Orwell", 50d);
        livrariaOnline.adicionarLivro("https://amzn.to/47Umiun",
                "A Revolução dos Bichos", "George Orwell", 7.05d);
        livrariaOnline.adicionarLivro("https://amzn.to/3L1FFI6",
                "Caixa de Pássaros - Bird Box: Não Abra os Olhos", "Josh Malerman", 19.99d);
        livrariaOnline.adicionarLivro("https://amzn.to/3OYb9jk",
                "Malorie", "Josh Malerman", 5d);
        livrariaOnline.adicionarLivro("https://amzn.to/45HQE1L",
                "E Não Sobrou Nenhum", "Agatha Christie", 50d);
        livrariaOnline.adicionarLivro("https://amzn.to/45u86q4",
                "Assassinato no Expresso do Oriente", "Agatha Christie", 5d);

        System.out.println("Livros ordenados por preço: \n" + livrariaOnline.exibirLivrosOrdenadosPorPreco());

        System.out.println("Livros ordenados por autor: \n" + livrariaOnline.exibirLivrosOrdenadosPorAutor());

        livrariaOnline.pesquisarLivrosPorAutor("George Orwell");

        System.out.println("Livro mais caro: " + livrariaOnline.obterLivroMaisCaro());
        System.out.println("Livro mais barato: " + livrariaOnline.obterLivroMaisBarato());

        livrariaOnline.removerLivro("1984");
        System.out.println(livrariaOnline.livrosMap);
    }
}
