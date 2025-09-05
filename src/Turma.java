import java.util.ArrayList;

public class Turma {
    private String nometurma;
    private ArrayList<Aluno> alunos;

    public Turma(String nometurma) {
        this.nometurma = nometurma;
        this.alunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno){
        if (aluno.getNota() < 0 || aluno.getNota() > 10) {
            System.out.println("Erro: nota inválida! A nota deve estar entre 0 e 10.");
            return;
        }

        if (buscarAlunoPorMatricula(aluno.getMatricula()) != null) {
            System.out.println("Erro: já existe um aluno com a matrícula " + aluno.getMatricula() + "!");
        } else {
            alunos.add(aluno);
            System.out.println("Aluno " + aluno.getNome() + " adicionado!");
        }
    }


    public void listarAlunos(){
        if (alunos.isEmpty()){
            System.out.println("Nenhum aluno cadrastado.");
        }else {
            for(Aluno a : alunos){
                a.exibirInfo();
                System.out.println("---Listado---");
            }
        }
    }

    public  Aluno buscarAlunoPorMatricula(int matricula) {
        for (Aluno a : alunos){
            if (a.getMatricula() == matricula){
                return a;
            }
        }
        return null;
    }

    public void removerAluno(int matricula){
        Aluno aluno = buscarAlunoPorMatricula(matricula);
        if (aluno != null){
            alunos.remove(aluno);
            System.out.println("Aluno removido com sucesso ");
        }else{
            System.out.println("Aluno nao encontrado ");
        }
    }
    public double calcularMediaTurma(){
        if (alunos.isEmpty()){
            return 0.0;
        }
        double soma = 0;
        for(Aluno a : alunos){
            soma += a.getNota();
        }
        return soma / alunos.size();
    }
    public Aluno alunoMaiorNota() {
        if (alunos.isEmpty()) {
            return null;
        }
        Aluno maior = alunos.get(0);
        for (Aluno a : alunos) {
            if (a.getNota() > maior.getNota()) {
                maior = a;
            }
        }
        return maior;
    }

    public Aluno alunoMenorNota() {
        if (alunos.isEmpty()) {
            return null;
        }
        Aluno menor = alunos.get(0);
        for (Aluno a : alunos) {
            if (a.getNota() < menor.getNota()) {
                menor = a;
            }
        }
        return menor;
    }


    public int quantidadeAlunos() {
        return alunos.size();
    }
}
