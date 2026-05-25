import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Aluno> alunos = new ArrayList<>();

        alunos.add(new Aluno("Kevin Wallen", "2024001", "Engenharia", 8.5));
        alunos.add(new Aluno("Jão Ballao da Silva", "2024002", "Administração", 6.0));
        alunos.add(new Aluno("Maria Raimunda Ferreira Silva", "2024003", "Informática", 3.5));
        alunos.add(new Aluno("Neymar JR", "2024004", "Direito", 5.5));

        for (Aluno aluno : alunos) {
            SituacaoAluno situacao = SituacaoAluno.verificar(aluno.getNotaFinal());

            System.out.println("Aluno: " + aluno.getNome());
            System.out.println("Matrícula: " + aluno.getMatricula());
            System.out.println("Curso: " + aluno.getCurso());
            System.out.println("Nota: " + aluno.getNotaFinal());
            System.out.println("Situação: " + situacao);
            System.out.println("                        ");
        }
    }
}
