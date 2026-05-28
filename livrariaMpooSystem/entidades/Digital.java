package entidades;

public abstract class Digital extends Material{
	public String prazoLicenca;

	public Digital(String titulo, String prazoLicenca) {
		super(titulo);
		this.prazoLicenca = prazoLicenca;
	}

	public Digital(String titulo, double preco, int anoPublicacao, int quantidadeEstoque, Autor autor,
			String prazoLicenca) {
		super(titulo, preco, anoPublicacao, quantidadeEstoque, autor);
		this.prazoLicenca = prazoLicenca;
	}

	public String getPrazoLicenca() {
		return prazoLicenca;
	}
	
	
	
}
