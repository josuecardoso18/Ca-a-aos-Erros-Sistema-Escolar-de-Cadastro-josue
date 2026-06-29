package com.github.app.model.aluno;

// DTO responsável por retornar informações resumidas dos alunos.
public record DadosListagemAluno(
    Integer id,
    String nome,
    String email,
    String ra,
    String curso
) {
    public DadosListagemAluno(Aluno aluno) {
        this(
            aluno.getId(),
            aluno.getNome(), // ERRO 4: O nome do aluno estava sendo retornado incorretamente. O correto é usar aluno.getNome().
            aluno.getEmail(),  // ERRO 4: O e-mail do aluno estava sendo retornado incorretamente. O correto é usar aluno.getEmail().
            aluno.getRa(),
            aluno.getCurso()
        );
    }
}
