package entidades;

import util.InformacaoTecnica;

public class Revista extends Impresso{
	protected String ISSN;
	protected String tema;
	protected int mesPublicao;
	protected boolean isEdicaoEspecial;
	public Revista(String titulo, String tipoCapa, String iSSN, String tema, int mesPublicao,
			boolean isEdicaoEspecial) {
		super(titulo, tipoCapa);
		ISSN = iSSN;
		this.tema = tema;
		this.mesPublicao = mesPublicao;
		this.isEdicaoEspecial = isEdicaoEspecial;
	}
	public Revista(String titulo, double preco, int anoPublicacao, int quantidadeEstoque, Autor autor, String tipoCapa,
			String iSSN, String tema, int mesPublicao, boolean isEdicaoEspecial) {
		super(titulo, preco, anoPublicacao, quantidadeEstoque, autor, tipoCapa);
		ISSN = iSSN;
		this.tema = tema;
		this.mesPublicao = mesPublicao;
		this.isEdicaoEspecial = isEdicaoEspecial;
	}
	@Override
	public String definirSecao() {
		// TODO Auto-generated method stub
		return "Revistas";
	}
	@Override
	public String definirDetalhesTecnicos() {
		// TODO Auto-generated method stub
		return String.format("Detalhes Tecnicos: ", InformacaoTecnica.TRIAGEM_LIMITADA);
	}
	@Override
	public String toString() {
		return "Revista [ISSN=" + ISSN + ", tema=" + tema + ", mesPublicao=" + mesPublicao + ", isEdicaoEspecial="
				+ isEdicaoEspecial + ", codBarras=" + codBarras + ", titulo=" + titulo + ", preco=" + preco
				+ ", anoPublicacao=" + anoPublicacao + ", quantidadeEstoque=" + quantidadeEstoque + ", autor=" + autor
				+ ", secao=" + secao + "]";
	}
	
	
	
}
