package br.sp.senai.escola.exception;

public class RecursoNaoEncontradoException 
			extends RuntimeException{
	
	public RecursoNaoEncontradoException() {
		super("Recurso Não Encontrado!");
	}
	
	public RecursoNaoEncontradoException(String msg) {
		super(msg);
	}

}
