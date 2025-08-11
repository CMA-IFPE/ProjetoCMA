package com.ifpe.projetoCMA.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ifpe.projetoCMA.entity.Coreografia;

public interface RepositorioCoreografia extends JpaRepository<Coreografia, Long> {

	Optional<Coreografia> findByIdAndAutor_Id(Long coreoID, Long userID);
	
	Optional<Coreografia> findByIdAndTurma_Id(Long coreoID, Long turmaID);


	Page<Coreografia> findAllByAutor_Id(Long userID, PageRequest pagina);
	
	Page<Coreografia> findAllByTurma_IdAndAutor_Id(Long turmaID, Long autorID, PageRequest pagina);



}
