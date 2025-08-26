package main.java.set.Pesquisa;

import java.util.HashSet;
import java.util.Set;

public class AgendaContatos {
    private Set<Contato> contatoSet;

    public AgendaContatos() {
        this.contatoSet = new HashSet<>();
    }

    public void adicionarContato(String nome, int numero) {
        this.contatoSet.add(new Contato(nome, numero));
    }

    public void exibirContatos() {
        System.out.println(contatoSet);
    }

    public Set<Contato> pequisarPorNome(String nome) {
        Set<Contato> contatosPorNome = new HashSet<>();
        for (Contato contato : contatoSet) {
            if(contato.getNome().startsWith(nome)){
                contatosPorNome.add(contato);
            }
        }
        return contatosPorNome;
    }

    public Contato atualizarContato(String nome, int numero) {
        Contato contatoAtualizado = null;
        for (Contato contato : contatoSet) {
            if(contato.getNome().equalsIgnoreCase(nome)){
                contato.setNumero(numero);
                contatoAtualizado = contato;
                break;
            }
        }
        return contatoAtualizado;
    }

    public static void main(String[] args) {
        AgendaContatos agendaContatos = new AgendaContatos();

        agendaContatos.exibirContatos();

        agendaContatos.adicionarContato("Maria", 123412);
        agendaContatos.adicionarContato("Maria", 123412312);
        agendaContatos.adicionarContato("Maria Paula", 829412);
        agendaContatos.adicionarContato("Maria Hassh", 990412);
        agendaContatos.adicionarContato("Paula Nogueira", 12412);

        agendaContatos.exibirContatos();

        System.out.println(agendaContatos.pequisarPorNome("Maria"));

        System.out.println("Contato atualizado: " + agendaContatos.atualizarContato("Maria", 555555));

        agendaContatos.exibirContatos();

    }
}
