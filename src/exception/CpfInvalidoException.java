package exception;

public class CpfInvalidoException extends Exception{
	public String mensagem;
	
	public CpfInvalidoException(String mensagem) {
		super(mensagem);
	}
}
