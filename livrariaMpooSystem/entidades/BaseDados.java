package entidades;

import java.util.ArrayList;

public class BaseDados {
	private static ArrayList<Material> materiais;
	
	public static void createBase() {
		materiais = new ArrayList<Material>();
		inicializarBase();
	}
	
//	public static String gerarCodBarras() {
//		return String.format("MAT-%05d", ++contador);
//	}
	
	private static void inicializarBase() {
		
		Autor a1 = new Autor(null, "Tech demery", "tech@gmail.com", true);
		Autor a2 = new Autor(null, "Tech demery", "tech@gmail.com", true);
		Autor a3 = new Autor("Java moderno", "Tech Demery", "tech@gmail.com", true);
		Autor a4 = new Autor("1984","ana souza", "ana@gmail.com", true);
		
		
		
		Livro c11 = new Livro("Dom casmurro", 79.9, 1899, 15, a1, null, "978-85-12345-01-1","Romance", false);
		adicionarMaterial(c11);
		//materiais.add(c11);
		
		Revista r1 = new Revista("Tech Mundo", 24.9, 2026, 40, a2, null, "9876-5432", "Tecnologia", 5, false);
		adicionarMaterial(r1);
		//materiais.add(r1);
		
		Ebook e1 = new Ebook("Java moderno", 39.9, 2025, 100, a3, null, true, "Android, windows e kindle");
		adicionarMaterial(e1);
		//materiais.add(e1);
		
		Ebook e2 = new Ebook("1984", 19.9, 2020, 50, a4, "10/01/2022", false, "PDF EPUB");
		adicionarMaterial(e2);
		//materiais.add(e2);
		
	}
	
	public static Material buscarMaterial(String codBarras) {
		if (codBarras == null || codBarras.equalsIgnoreCase(""))
			return null;
		for (Material materialCurrent : materiais) {
			if (codBarras == materialCurrent.codBarras)
				return materialCurrent;
		}
		return null;	
	}
	
	public static boolean isMaterial(String codBarras) {
		if(buscarMaterial(codBarras) != null)
			return true;
		return false;
	}
	
	public static boolean isMaterial(Material material) {
		if(buscarMaterial(material.codBarras) != null)
			return true;
		return false;
	}
	
	public static boolean adicionarMaterial(Material material) {
		
		Material materialTemp = material;
		
		if (material.codBarras == null || material.codBarras.equalsIgnoreCase(""))
			return false;
		if (isMaterial(materialTemp))
			return false;
		return materiais.add(materialTemp);
	}
	
	
	
	public static boolean removerMaterial(String codBarras) {
		
		Material materialTemp = buscarMaterial(codBarras);
		return materiais.remove(materialTemp);
		}
	

	public static ArrayList<Livro> listLivros() {
		ArrayList<Livro> livroTemp = new ArrayList<Livro>();
		
		for (Material materialCurrent : materiais) {
			
		if (materialCurrent instanceof Livro) 
			if (materialCurrent != null)
				livroTemp.add((Livro) materialCurrent);
		}
		return livroTemp;
	}

	public static ArrayList<Ebook> listEbooks() {
		ArrayList<Ebook> ebookTemp = new ArrayList<Ebook>();
		
		for (Material materialCurrent : materiais) {
			
		if (materialCurrent instanceof Ebook) 
			if (materialCurrent != null)
				ebookTemp.add((Ebook) materialCurrent);
		}
		return ebookTemp;
	}
	
	public static ArrayList<Material> listMateriaisAutoresNacionais() {
		ArrayList<Material> nacionaisTemp = new ArrayList<Material>();
		
		for (Material materialCurrent : materiais) {
			
			if (materialCurrent.autor.isNacional())
				nacionaisTemp.add(materialCurrent);
		}
		return nacionaisTemp;
	}
	
	public static void atualizarEstoqueDigitalExpirados() {
		
	}
	
}
