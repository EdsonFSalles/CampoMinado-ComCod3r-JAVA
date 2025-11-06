package br.com.projetoCod3r.cm.modelo;

import br.com.projetoCod3r.cm.visao.TabuleiroConsole;

public class Aplicacao {
	public static void main(String[] args) {
		
		Tabuleiro tabuleiro = new Tabuleiro(10, 10, 15);
		new TabuleiroConsole(tabuleiro);
		
		System.out.println(tabuleiro);
		
	}
}
