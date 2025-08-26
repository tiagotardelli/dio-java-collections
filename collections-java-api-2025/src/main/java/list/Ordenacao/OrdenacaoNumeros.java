package Ordenacao;

import java.util.*;

public class OrdenacaoNumeros {
    private List<Integer> listaNumeros;

    public OrdenacaoNumeros() {
        Random random = new Random();
        this.listaNumeros = new ArrayList();

        for (int i = 0; i < 10; i++) {
            int randomNumber = random.nextInt(100);
            listaNumeros.add(randomNumber);
        }
    }

    public void adicionarNumero(int numero) {
        this.listaNumeros.add(numero);
    }

    public List<Integer> ordenarAscendente() {
        List<Integer> listaNumerosAscendente = new  ArrayList<Integer>(this.listaNumeros);
        if (!listaNumeros.isEmpty()) {
            Collections.sort(listaNumerosAscendente);
            return listaNumerosAscendente;
        } else {
            throw new RuntimeException("Lista vazia");
        }
    }

    public List<Integer> ordenarDescendente() {
        List<Integer> listaNumerosDescendente = new ArrayList<Integer>(this.listaNumeros);
        if (!listaNumeros.isEmpty()) {
            listaNumerosDescendente.sort(Collections.reverseOrder());
            return listaNumerosDescendente;
        } else {
            throw new RuntimeException("Lista vazia");
        }
    }

    public void exibirNumeros(){
        if(!listaNumeros.isEmpty()){
            System.out.println(this.listaNumeros);
        }else {
            System.out.println("Lista vazia");
        }
    }

    public static void main(String[] args) {
        OrdenacaoNumeros numeros = new OrdenacaoNumeros();

        numeros.adicionarNumero(2);
        numeros.adicionarNumero(5);
        numeros.adicionarNumero(8);
        numeros.adicionarNumero(10);
        numeros.adicionarNumero(12);
        numeros.exibirNumeros();

        System.out.println("##########################");
        System.out.println("Ordenação Ascendente");
        System.out.println(numeros.ordenarAscendente());
        numeros.exibirNumeros();
        System.out.println("##########################");

        System.out.println("##########################");
        System.out.println("Ordenação Descendente");
        System.out.println(numeros.ordenarDescendente());
        numeros.exibirNumeros();
        System.out.println("##########################");
    }
}
