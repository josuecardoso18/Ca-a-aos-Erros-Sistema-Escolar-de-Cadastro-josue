package com.github.app.model.aluno;

import org.springframework.data.jpa.repository.JpaRepository;

// ERRO 8: O JpaRepository estava usando String como tipo do ID. O correto é Integer.
public interface AlunoRepository extends JpaRepository<Aluno, Integer> {
}
