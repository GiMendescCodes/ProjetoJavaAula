package excecoes;

public class ExcecaoSimples extends Exception{

	private static final long serialVersionUID = 1L;
	
	//metodo contruotor vazio
	public ExcecaoSimples () {}
    
	public ExcecaoSimples (String mensagem) {
		super(mensagem);
	}
}
