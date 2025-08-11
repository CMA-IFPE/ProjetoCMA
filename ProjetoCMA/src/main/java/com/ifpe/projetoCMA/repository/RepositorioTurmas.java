package com.ifpe.projetoCMA.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifpe.projetoCMA.entity.Turma;

public interface RepositorioTurmas extends JpaRepository<Turma, Long> {

	public Optional<Turma> findByNome(String nome);

	public Optional<Turma> findByIdAndProfessor_Id(Long idTurma, Long idProfessor);

}
