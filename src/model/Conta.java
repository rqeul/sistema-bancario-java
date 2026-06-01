package model;
import exception.*;
public abstract class Conta {
	protected Cliente cliente;
	protected double saldo;
	
		public Conta(Cliente cliente) {
		this.cliente = cliente;
	}

	public void sacar(double valor) throws SaldoInsuficienteException{
		if(this.saldo < valor) throw new SaldoInsuficienteException("Saldo insuficiente para a operação.");
		this.saldo -= valor;
	}
	
	public void depositar(double valor) {
		this.saldo += valor;
	}
	
	public void transferePara(Conta contaDestino, double valor) throws SaldoInsuficienteException{
		this.sacar(valor);
		contaDestino.depositar(valor);
	}
	
	public double getSaldo() {
		return saldo;
	}
	public Cliente getCliente(){
		return this.cliente;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	public void exibirDadosDaConta() {
		System.out.println("Nome: "+this.getCliente().getNome());
		System.out.println("CPF: "+this.getCliente().getCpf());
		System.out.println("Saldo disponível: "+this.getSaldo());
	}

}
