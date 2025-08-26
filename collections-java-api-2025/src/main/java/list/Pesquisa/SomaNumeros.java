package Pesquisa;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SomaNumeros {
    private List<Integer> listaNumeros;

    public SomaNumeros() {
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

    public void calcularSoma() {
        int soma = 0;
        for (int i = 0; i < this.listaNumeros.size(); i++) {
            soma += this.listaNumeros.get(i);
        }
    }

    public int encontrarMaiorNumero() {
        int maior = 0;
        for (int i = 0; i < this.listaNumeros.size(); i++) {
            if (this.listaNumeros.get(i) > maior) {
                maior = this.listaNumeros.get(i);
            }
        }
        return maior;
    }

    public int encontrarMenorNumero() {
        int menor = this.listaNumeros.get(0);
        for (int i = 0; i < this.listaNumeros.size(); i++) {
            if (this.listaNumeros.get(i) < menor) {
                menor = this.listaNumeros.get(i);
            }
        }
        return menor;
    }

    public void exibirNumeros(){
        System.out.println(this.listaNumeros);
    }

    public static void main(String[] args) {
        SomaNumeros soma = new SomaNumeros();
        soma.exibirNumeros();
        soma.adicionarNumero(1);
        soma.adicionarNumero(2);
        soma.exibirNumeros();

        System.out.println("Maior número: " + soma.encontrarMaiorNumero());
        System.out.println("Menor número: " + soma.encontrarMenorNumero());
    }

}
