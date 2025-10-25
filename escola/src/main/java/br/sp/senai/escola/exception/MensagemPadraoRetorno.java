package br.sp.senai.escola.exception;

import java.time.LocalDate;

public class MensagemPadraoRetorno {
	private LocalDate dtOcorrencia;
	private String mensagem;
	private String detalhes;

	public MensagemPadraoRetorno(LocalDate dtOcorrencia, String mensagem, String detalhes) {
		this.dtOcorrencia = dtOcorrencia;
		this.mensagem = mensagem;
		this.detalhes = detalhes;
	}

	public LocalDate getDtOcorrencia() {
		return dtOcorrencia;
	}

	public void setDtOcorrencia(LocalDate dtOcorrencia) {
		this.dtOcorrencia = dtOcorrencia;
	}

	public String getMensagem() {
		return mensagem;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}

	public String getDetalhes() {
		return detalhes;
	}

	public void setDetalhes(String detalhes) {
		this.detalhes = detalhes;
	}
	
	
	
}
