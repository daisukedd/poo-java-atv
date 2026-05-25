Sistema de Cadastro de Alunos
Sistema simples para cadastrar aluno.
 Cada aluno deve possuir:
 - Nome
 - Matricula
 - Curso
 - Nota Final (Aqui imagino que seja apenas uma nota e não possivel  média)

 Será necessario a criação de uma classe chamada "Aluno" com os atributos necesarios e um method "verificarSituacao", o method em questao deve verficiar se a nota foi maior ou igual a 7 para retornar "Aprovado" ou "Recuperação" se a nota for maior ou igual a 5 e menor que 7, ou "Reprovado" se a nota for menor que 5.

 Tarefas: Implementar a classe "Aluno" e crie um "objeto no método main pata testar a situação de um aluno"


Aluno.java
SituacaoAluno.java
Main.java


Teste do sistema:
test/AlunoTest.java

 ## To-Do
 Talvez rola até implementar um Backend com PostgreSQL para armazenar os dados dos alunos, mas isso é opcional e pode ser feito depois. O foco principal é a implementação da classe "Aluno" e o método "verificarSituacao". 