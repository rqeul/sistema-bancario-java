package model;

import exception.CpfInvalidoException;

public class Cliente {
	private String nome;
	private String cpf;
	public Cliente(String nome, String cpf) throws CpfInvalidoException{
		setCpf(cpf);
		setNome(nome);
	}
	
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) throws CpfInvalidoException{
		if(cpf == null) throw new CpfInvalidoException("O CPF não pode ser nulo. Preencha o campo corretamente!");
		cpf = cpf.replaceAll("[^0-9]", "");
		if (cpf.length() != 11) throw new CpfInvalidoException("CPF inválido! Verifique os dados.");
		this.cpf = cpf;
	}
}
