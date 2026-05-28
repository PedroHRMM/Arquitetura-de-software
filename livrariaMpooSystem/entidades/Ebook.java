package entidades;

import util.InformacaoTecnica;

public class Ebook extends Digital{
	protected boolean isProtecao;
	protected String compatibilidade;
	public Ebook(String titulo, String prazoLicenca, boolean isProtecao, String compatibilidade) {
		super(titulo, prazoLicenca);
		this.isProtecao = isProtecao;
		this.compatibilidade = compatibilidade;
	}
	public Ebook(String titulo, double preco, int anoPublicacao, int quantidadeEstoque, Autor autor,
			String prazoLicenca, boolean isProtecao, String compatibilidade) {
		super(titulo, preco, anoPublicacao, quantidadeEstoque, autor, prazoLicenca);
		this.isProtecao = isProtecao;
		this.compatibilidade = compatibilidade;
	}
	@Override
	public String definirSecao() {
		// TODO Auto-generated method stub
		return "Materiais Digitais";
	}
	@Override
	public String definirDetalhesTecnicos() {
		// TODO Auto-generated method stub
		return String.format("Detalhes técnicos", InformacaoTecnica.ATIVACAO_DRM);
	}
	@Override
	public String toString() {
		return "Ebook [isProtecao=" + isProtecao + ", compatibilidade=" + compatibilidade + ", prazoLicenca="
				+ prazoLicenca + ", codBarras=" + codBarras + ", titulo=" + titulo + ", preco=" + preco
				+ ", anoPublicacao=" + anoPublicacao + ", quantidadeEstoque=" + quantidadeEstoque + ", autor=" + autor
				+ ", secao=" + secao + "]";
	}
	
	
	
}
