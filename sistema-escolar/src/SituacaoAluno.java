public enum SituacaoAluno {
    APROVADO,
    RECUPERACAO,
    REPROVADO;

    public static SituacaoAluno verificar(double notaFinal) {
        if (notaFinal >= 7.0) {
            return APROVADO;
        } else if (notaFinal >= 5.0) {
            return RECUPERACAO;
        } else {
            return REPROVADO;
        }
    }
}
