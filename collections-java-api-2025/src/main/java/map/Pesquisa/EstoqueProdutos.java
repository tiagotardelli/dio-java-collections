package main.java.map.Pesquisa;

import java.util.HashMap;
import java.util.Map;

public class EstoqueProdutos {
    private Map<Long, Produto> estoqueProdutosMap;

    public EstoqueProdutos() {
        this.estoqueProdutosMap = new HashMap<>();
    }

    public void adicionarProduto(long cod, String nome, double preco, int quantidade ) {
        estoqueProdutosMap.put(cod, new Produto(nome, preco, quantidade));
    }

    public void exibirProdutos() {
        System.out.println(estoqueProdutosMap);
    }

    public double calcularValorTotalEstoque() {
        double valorTotalEstoque = 0d;
        if(!estoqueProdutosMap.isEmpty()){
            for(Produto produto : estoqueProdutosMap.values()){
                valorTotalEstoque += produto.getQuantidade2() * produto.getPreco2();
            }
        }
        return valorTotalEstoque;
    }

    public Produto obterProdutoMaisCaro() {
        Produto produtoMaisCaro = null;
        double maiorPreco = Double.MIN_VALUE;
        if(!estoqueProdutosMap.isEmpty()){
            for(Produto produto : estoqueProdutosMap.values()){
                if(produto.getPreco2() > maiorPreco){
                    maiorPreco = produto.getPreco2();
                    produtoMaisCaro = produto;
                }
            }
        }
        return produtoMaisCaro;
    }

    public Produto obterProdutoMenorPreco() {
        Produto produtoMenorPreco = null;
        double menorPreco = Double.MAX_VALUE;
        if(!estoqueProdutosMap.isEmpty()){
            for(Produto produto : estoqueProdutosMap.values()){
                if(produto.getPreco2() < menorPreco){
                    menorPreco = produto.getPreco2();
                    produtoMenorPreco = produto;
                }
            }
        }
        return produtoMenorPreco;
    }

    public Produto obterProdutoMaiorQuantidadeValorTotalNoEstoque() {
        Produto produtoMaiorQuantidadeValor = null;
        double maiorQuantidadeValor = Double.MIN_VALUE;
        if(!estoqueProdutosMap.isEmpty()){
            for(Produto produto : estoqueProdutosMap.values()){
                double valorTotalQuantidade = produto.getQuantidade2() * produto.getPreco2();
                if(valorTotalQuantidade > maiorQuantidadeValor){
                    maiorQuantidadeValor = valorTotalQuantidade;
                    produtoMaiorQuantidadeValor = produto;
                }
            }
        }
        return produtoMaiorQuantidadeValor;
    }

    public static void main(String[] args) {
        EstoqueProdutos estoqueProdutos = new EstoqueProdutos();
        estoqueProdutos.exibirProdutos();

        estoqueProdutos.adicionarProduto(1L, "Produto A", 5.0, 10);
        estoqueProdutos.adicionarProduto(2L, "Produto B", 15.0, 5);
        estoqueProdutos.adicionarProduto(3L, "Produto C", 25.0, 2);
        estoqueProdutos.adicionarProduto(4L, "Produto D", 3.0, 10);

        System.out.println("Valor Total do estoque: R$ " + estoqueProdutos.calcularValorTotalEstoque());

        System.out.println("Produto mais caro: " + estoqueProdutos.obterProdutoMaisCaro());
        System.out.println("Produto mais barato: " + estoqueProdutos.obterProdutoMenorPreco());
        System.out.println("Produto mais caro no estoque considerando quantidade: " +
                estoqueProdutos.obterProdutoMaiorQuantidadeValorTotalNoEstoque());
    }
}
