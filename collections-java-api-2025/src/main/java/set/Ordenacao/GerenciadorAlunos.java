package main.java.set.Ordenacao;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class GerenciadorAlunos {
    private Set<Aluno> alunoSet;

    public GerenciadorAlunos() {
        this.alunoSet = new HashSet<>();
    }

    private void adicionarAluno(String nome, long matricula, double media){
        alunoSet.add(new Aluno(nome, matricula, media));
    }

    private void removerAluno(long matricula){
        Aluno alunoParaRemover = null;
        if(!alunoSet.isEmpty()){
            for(Aluno aluno : alunoSet){
                if(aluno.getMatricula() == matricula){
                    alunoParaRemover = aluno;
                    break;
                }
            }
            if (alunoParaRemover != null){
                alunoSet.remove(alunoParaRemover);
                System.out.println("Aluno removido com sucesso!");
            } else {
                System.out.println("Matrícula não localizada!");
            }
        }  else {
            System.out.println("Lista de alunos está vazia");
        }
    }

    public Set<Aluno> exibirAlunosPorNome() {
        Set<Aluno> alunosPorNome = new TreeSet<>(alunoSet);
        return alunosPorNome;
    }

    public Set<Aluno> exibirAlunosPorNota() {
        Set<Aluno> alunosPorMatricula = new TreeSet<>(new ComparatorPorNota());
        alunosPorMatricula.addAll(alunoSet);
        return alunosPorMatricula;
    }

    public static void main(String[] args) {
        GerenciadorAlunos gerenciadorAlunos = new GerenciadorAlunos();

        gerenciadorAlunos.adicionarAluno("Tiago Tardelli", 123456L, 7.5);
        gerenciadorAlunos.adicionarAluno("João Leite", 123457L, 6.0);
        gerenciadorAlunos.adicionarAluno("Amanda Moraes", 123458L, 5.8);
        gerenciadorAlunos.adicionarAluno("Junior Vieira", 123459L, 4.5);
        gerenciadorAlunos.adicionarAluno("Joana Costa", 123460L, 10.0);

        gerenciadorAlunos.removerAluno(2L);
        gerenciadorAlunos.removerAluno(123460L);
        System.out.println(gerenciadorAlunos.alunoSet);

        System.out.println(gerenciadorAlunos.exibirAlunosPorNome());
        System.out.println(gerenciadorAlunos.exibirAlunosPorNota());
    }
}
