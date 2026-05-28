package entidades;

public abstract class Impresso extends Material{
	private String tipoCapa;

	public Impresso(String titulo, String tipoCapa) {
		super(titulo);
		this.tipoCapa = tipoCapa;
	}

	public Impresso(String titulo, double preco, int anoPublicacao, int quantidadeEstoque, Autor autor,
			String tipoCapa) {
		super(titulo, preco, anoPublicacao, quantidadeEstoque, autor);
		this.tipoCapa = tipoCapa;
	}


	
}
