package model;
import interfaces.Tributavel;
public class ContaCorrente extends Conta implements Tributavel{
	
	public ContaCorrente(Cliente cliente) {
		super(cliente);
	}
	@Override
    public double calcularTaxa() {
        return this.saldo * 0.01;
    }
}
