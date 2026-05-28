package entidades;

public class Autor extends Material{
	private String nome;
	private String email;
	private boolean isNacional;
	public Autor(String titulo, String nome, String email, boolean isNacional) {
		super(titulo);
		this.nome = nome;
		this.email = email;
		this.isNacional = isNacional;
	}
	public Autor(String titulo, double preco, int anoPublicacao, int quantidadeEstoque, Autor autor, String nome,
			String email, boolean isNacional) {
		super(titulo, preco, anoPublicacao, quantidadeEstoque, autor);
		this.nome = nome;
		this.email = email;
		this.isNacional = isNacional;
	}
	@Override
	public String definirSecao() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String definirDetalhesTecnicos() {
		// TODO Auto-generated method stub
		return null;
	}
	public boolean isNacional() {
		return isNacional;
	}
	
	
	
	
	
}
