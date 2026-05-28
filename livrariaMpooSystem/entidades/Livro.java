package entidades;

import util.InformacaoTecnica;

public class Livro extends Impresso{
	protected String ISBN;
	protected String genero;
	protected boolean isIlustracao;
	public Livro(String titulo, String tipoCapa, String iSBN, String genero, boolean isIlustracao) {
		super(titulo, tipoCapa);
		ISBN = iSBN;
		this.genero = genero;
		this.isIlustracao = isIlustracao;
	}
	public Livro(String titulo, double preco, int anoPublicacao, int quantidadeEstoque, Autor autor, String tipoCapa,
			String iSBN, String genero, boolean isIlustracao) {
		super(titulo, preco, anoPublicacao, quantidadeEstoque, autor, tipoCapa);
		ISBN = iSBN;
		this.genero = genero;
		this.isIlustracao = isIlustracao;
	}
	@Override
	public String definirSecao() {
		return "Livro";
	}
	@Override
	public String definirDetalhesTecnicos() {
		return String.format("Detalhes Tecnicos: ", InformacaoTecnica.getDIREITOS_AUTORAIS());
	}
	
	
	
	
}
