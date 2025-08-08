package com.ifpe.projetoCMA.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ifpe.projetoCMA.entity.CoreoDidatica;
import com.ifpe.projetoCMA.entity.Turma;

public interface RepositorioCoreoDidatica extends JpaRepository<CoreoDidatica, Long> {

	List<CoreoDidatica> findAllByTurmaproprietaria(Turma turma);

	Page<CoreoDidatica> findAllByTurmaproprietaria(Turma turma, PageRequest pagina);
	Page<CoreoDidatica> findAllByTurmaproprietariaAndPermissaoacesso(Turma turma,Boolean permissao, PageRequest pagina);

	Optional<CoreoDidatica> findByIdAndTurmaproprietaria(Long coreoid, Turma turma);

	Optional<CoreoDidatica> findByIdAndTurmaproprietariaAndPermissaoacesso(Long coreoid,Turma turma, boolean acesso);


}
