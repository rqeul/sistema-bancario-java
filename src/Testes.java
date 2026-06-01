import model.*;
import exception.*;

public class Testes {

	public static void main(String [] args) {
		try {
		Cliente cli = new Cliente("Raquel", "171.309.747-99");
		ContaCorrente c1 = new ContaCorrente(cli);
		c1.depositar(10000);
		c1.sacar(2000);
		double tributos = c1.calcularTaxa();
		System.out.println("Tributos: "+tributos);
		}catch (CpfInvalidoException e) {
			System.out.println("CPF inválido! Verifique os dados novamente. "+e.getMessage());
		}catch (SaldoInsuficienteException e) {
			System.out.println("Saldo insuficiente para realizar a operação."+e.getMessage());
	}
				
}
	
}