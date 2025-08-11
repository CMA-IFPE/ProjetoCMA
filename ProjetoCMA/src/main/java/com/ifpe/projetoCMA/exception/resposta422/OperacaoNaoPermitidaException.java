package com.ifpe.projetoCMA.exception.resposta422;

public class OperacaoNaoPermitidaException extends RuntimeException {

	public OperacaoNaoPermitidaException(){
		super();
	}
	
	public OperacaoNaoPermitidaException(String mensagem){
		super(mensagem);
	}
}
