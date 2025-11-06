package br.com.projetoCod3r.cm.modelo;

import org.junit.jupiter.api.Test;

public class TabuleiroTeste {

	@Test
	void testeAbrirCampo() {
		Tabuleiro tabuleiro = new Tabuleiro( 6,6,2);
		tabuleiro.abrir(3,2);

		System.out.println(tabuleiro);
	}
	
	@Test
	void testeMarcarCampo() {
		Tabuleiro tabuleiro = new Tabuleiro( 6,6,2);
		tabuleiro.alternarMarcado(3,2);

		System.out.println(tabuleiro);
	}
}
