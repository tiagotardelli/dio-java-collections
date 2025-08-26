package OperacoesBasicas;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras {
    private List<Item> itemList;

    public CarrinhoDeCompras() {
        this.itemList = new ArrayList<>();
    }

    public void adicionarItem(String nome, double preco, int quantidade) {
        itemList.add(new Item(nome, preco, quantidade));
    }

    public void removerItem(String nome) {
        List<Item> itensParaRemover = new ArrayList<>();
        if (!itemList.isEmpty()) {
            for (Item item : itemList) {
                if (item.getDescricao().equals(nome)) {
                    itensParaRemover.add(item);
                }
            }
            itemList.removeAll(itensParaRemover);
        } else {
            System.out.println("A lista está vazia");
        }
    }

    public void atualizarQuantidade(String nome, int quantidade) {
        for (Item item : itemList) {
            if (item.getDescricao().equals(nome)) {
                item.setQuantidade(quantidade);
            }
        }
    }

    public int obterNumeroTotalItens(){
        return itemList.size();
    }

    public void calcularValorTotal() {
        double valorTotal = 0d;
        if (itemList.isEmpty()) {
            for (Item item : itemList) {
                valorTotal += item.getPreco() * item.getQuantidade();
            }
            System.out.printf("O valor total da sua compra é: R$ %.2f%n", valorTotal);
        } else {
            System.out.println("A lista está vazia");
        }
    }

    public void obterItensCarrinho(){
        System.out.println(itemList);
    }

    public static void main(String[] args) {
        CarrinhoDeCompras carrinhoDeCompras = new CarrinhoDeCompras();

        carrinhoDeCompras.adicionarItem("Refrigerante", 10.00, 2);
        carrinhoDeCompras.adicionarItem("Bolacha", 1.50, 3);
        carrinhoDeCompras.adicionarItem("Doce", 1.0, 3);
        carrinhoDeCompras.obterItensCarrinho();
        System.out.println("O número total de elementos na lista é: " + carrinhoDeCompras.obterNumeroTotalItens());

        carrinhoDeCompras.removerItem("Doce");
        carrinhoDeCompras.obterItensCarrinho();
        carrinhoDeCompras.calcularValorTotal();
    }
}
