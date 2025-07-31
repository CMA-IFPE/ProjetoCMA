package com.ifpe.projetoCMA.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ifpe.projetoCMA.entity.CoreoDidatica;
import com.ifpe.projetoCMA.entity.Turma;

public interface RepositorioCoreoDidatica extends JpaRepository<CoreoDidatica, Long> {

	List<CoreoDidatica> findAllByTurmaproprietaria_Id(Turma turma);

}
