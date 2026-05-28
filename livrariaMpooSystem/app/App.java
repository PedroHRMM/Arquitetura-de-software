package app;

import entidades.BaseDados;
import entidades.Material;
import gui.MaterialViewer;

public class App {
	public static void main(String[] args) {
		BaseDados.createBase();
		
		System.out.println(BaseDados.listMateriaisAutoresNacionais());
		
		String msg = "=== Ficha Téccica ===";
		
		MaterialViewer.exibirDetalhesMaterial(msg + BaseDados.buscarMaterial("MAT001"));
		
		MaterialViewer.exibirDetalhesMaterial(msg + BaseDados.buscarMaterial("MAT002"));
		
		MaterialViewer.exibirDetalhesMaterial(msg + BaseDados.buscarMaterial("MAT003"));
		
		BaseDados.removerMaterial("MAT004");
		
	}
}
