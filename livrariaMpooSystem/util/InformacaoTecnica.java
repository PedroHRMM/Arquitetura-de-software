package util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import entidades.Material;

public class InformacaoTecnica {
	private static String DIREITOS_AUTORAIS = "imagens com direitos autorais preservados"; 
	public static String CONTEUDO_EXCLUSIVO = "Contém matérias e reportagens inéditas";
	public static String CONTEUDO_NAO_EXCLUSIVO = "Contém presente em outras edições";
	public static String TRIAGEM_LIMITADA = "Numero de exemplares limitado";
	public static String ATIVACAO_DRM = "Possui Digital Rights Management contra cópias;";
	
	public static boolean isLicencaExpirada(Material digital) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/mm/yyyy");
		LocalDate datavalidade = LocalDate.parse( materiais.getPrazolicenca , formatter);
	}

	public static String getDIREITOS_AUTORAIS() {
		return DIREITOS_AUTORAIS;
	}
	
	
	
	
}
