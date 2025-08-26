package main.java.set.Pesquisa;

import java.util.HashSet;
import java.util.Set;

public class ListaTarefas {
    private Set<Tarefa> tarefasSet;

    public ListaTarefas() {
        this.tarefasSet = new HashSet<>();
    }

    public void adicionarTarefa(String descricao) {
        this.tarefasSet.add(new Tarefa(descricao, false));
    }

    public void removerTarefa(String descricao) {
        Tarefa tarefaParaRemover = null;
        if(!this.tarefasSet.isEmpty()){
            for(Tarefa tarefa : this.tarefasSet){
                if(tarefa.getDescricao().equalsIgnoreCase(descricao)){
                    tarefaParaRemover = tarefa;
                    break;
                }
            }
            tarefasSet.remove(tarefaParaRemover);
        } else {
            System.out.println("A lista está vazia");
        }

        if (this.tarefasSet.contains(descricao)) {
            System.out.println("A Tarefa não existe na lista");
        } else {
            System.out.println("A Tarefa removida com sucesso.");
        }
    }

    public void exibirTarefa() {
        System.out.println(this.tarefasSet);
    }

    public void contarTarefas() {
        System.out.println(this.tarefasSet.size());
    }

    public Set<Tarefa> obterTarefasConcluidas() {
        Set<Tarefa> tarefasConcluidas = new HashSet<>();
        for (Tarefa tarefa : this.tarefasSet) {
            if (tarefa.getStatus()) {
                tarefasConcluidas.add(tarefa);
            }
        }
        return tarefasConcluidas;
    }

    public Set<Tarefa> obterTarefasPendentes() {
        Set<Tarefa> tarefasPendentes = new HashSet<>();
        for (Tarefa tarefa : this.tarefasSet) {
            if (!tarefa.getStatus()) {
                tarefasPendentes.add(tarefa);
            }
        }
        return tarefasPendentes;
    }

    public Tarefa marcarTarefaConcluida(String descricao) {
        Tarefa tarefaConcluida = null;
        for (Tarefa tarefa : this.tarefasSet) {
            if (tarefa.getDescricao().equals(descricao)) {
                tarefa.setStatus(true);
                tarefaConcluida = tarefa;
                break;
            }
        }
        return tarefaConcluida;
    }

    public Tarefa marcarTarefaPendete(String descricao) {
        Tarefa tarefaPendete = null;
        for (Tarefa tarefa : this.tarefasSet) {
            if (tarefa.getDescricao().equals(descricao)) {
                tarefa.setStatus(true);
                tarefaPendete = tarefa;
                break;
            }
        }
        return tarefaPendete;
    }

    public void limparListaTarefas() {
        this.tarefasSet.clear();
    }

    public static void main(String[] args) {
        ListaTarefas listaTarefas = new ListaTarefas();
        listaTarefas.exibirTarefa();

        listaTarefas.adicionarTarefa("Descricao 1");
        listaTarefas.adicionarTarefa("Descricao 1");
        listaTarefas.adicionarTarefa("Descricao 2");
        listaTarefas.adicionarTarefa("Descricao 3");

        listaTarefas.contarTarefas();
        listaTarefas.exibirTarefa();

        listaTarefas.removerTarefa("Descricao 1");
        listaTarefas.exibirTarefa();

        listaTarefas.marcarTarefaConcluida("Descricao 1");
        listaTarefas.marcarTarefaConcluida("Descricao 3");

        System.out.println("Tarefas concluídas " + listaTarefas.obterTarefasConcluidas());


        System.out.println("Taregas pendentes " + listaTarefas.obterTarefasPendentes());

        listaTarefas.limparListaTarefas();
        listaTarefas.exibirTarefa();
    }
}