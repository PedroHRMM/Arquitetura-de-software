package entidades;

public abstract class Material {
	public String codBarras;
	public String titulo;
	public double preco;
	public int anoPublicacao;
	public int quantidadeEstoque;
	public Autor autor;
	public String secao;
	private String detalhesTecnicos;
	
	public Material(String titulo) {
		super();
		this.titulo = titulo;
	}
	public Material(String titulo, double preco, int anoPublicacao, int quantidadeEstoque, Autor autor) {
		super();
		this.titulo = titulo;
		this.preco = preco;
		this.anoPublicacao = anoPublicacao;
		this.quantidadeEstoque = quantidadeEstoque;
		this.autor = autor;
	}
	
	public abstract String definirSecao();
	public abstract String definirDetalhesTecnicos();
	@Override
	public String toString() {
		return "Material [codBarras=" + codBarras + ", titulo=" + titulo + ", preco=" + preco + ", anoPublicacao="
				+ anoPublicacao + ", quantidadeEstoque=" + quantidadeEstoque + ", autor=" + autor + ", secao=" + secao
				+ ", detalhesTecnicos=" + detalhesTecnicos + "]";
	}
	
	
	
}
