public class Aluno {
    private String nome;
    private String matricula;
    private String curso;
    private double notaFinal;

    public Aluno(String nome, String matricula, String curso, double notaFinal) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
        this.notaFinal = notaFinal;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }

    public String verificarSituacao() {
        if (notaFinal >= 7.0) {
            return "Aprovado";
        } else if (notaFinal >= 5.0) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    public static void main(String[] args) {
        Aluno aluno = new Aluno("Maria Goes Silva", "2024001", "Informática", 8.5);
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Matrícula: " + aluno.getMatricula());
        System.out.println("Curso: " + aluno.getCurso());
        System.out.println("Nota Final: " + aluno.getNotaFinal());
        System.out.println("Situação: " + aluno.verificarSituacao());
    }
}
