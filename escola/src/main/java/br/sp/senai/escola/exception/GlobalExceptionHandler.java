package br.sp.senai.escola.exception;

import java.net.http.HttpRequest;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(RecursoNaoEncontradoException.class)
	public ResponseEntity<MensagemPadraoRetorno> ExecaoRecursoNaoEncontrado(
			RecursoNaoEncontradoException erro
			, HttpServletRequest request){
		
		var caminho = request.getRequestURL();
		var msg = new MensagemPadraoRetorno(
							LocalDate.now(), 
							erro.getMessage(), 
							caminho.toString());
		return new ResponseEntity<>(msg,HttpStatus.NOT_FOUND);		
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> ExcecaoValidacao(
			MethodArgumentNotValidException erro
			){
		return new ResponseEntity<>(
				erro.getMessage(),
				HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<?> excecao(
			                 RuntimeException erro,
							 WebRequest request){
		return new ResponseEntity<>(erro.getMessage(), 
			HttpStatus.INTERNAL_SERVER_ERROR); 
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> excecao(
						Exception erro,
							 WebRequest request){
		return new ResponseEntity<>(erro.getMessage(), 
			HttpStatus.INTERNAL_SERVER_ERROR); 
	}	

}
