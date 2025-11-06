package br.com.projetoCod3r.cm.modelo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.projetoCod3r.cm.excecoes.ExplosaoException;

public class CampoTeste {
	 
	
	private Campo campo;
	
	@BeforeEach
	void iniciarCampo() {
		campo =  new Campo(3, 3);
	}
	
	@Test
	void testeVizinhoDistancia1Esquerda() {
		Campo vizinho = new Campo(3, 2);
		boolean resultado = campo.adiconarVizinho(vizinho);
		assertTrue(resultado);
	}
	
	@Test
	void testeVizinhoDistancia1Direita() {
		Campo vizinho = new Campo(3, 4);
		boolean resultado = campo.adiconarVizinho(vizinho);
		assertTrue(resultado);
	}

	@Test
	void testeVizinhoDistancia1EmCima() {
		Campo vizinho = new Campo(2, 3);
		boolean resultado = campo.adiconarVizinho(vizinho);
		assertTrue(resultado);
	}

	@Test
	void testeNaoVizinhoDistancia1EmCima() {
		Campo vizinho = new Campo(1, 1);
		boolean resultado = campo.adiconarVizinho(vizinho);
		assertFalse(resultado);
	}
	
	@Test
	void testeAlternarMarcacao(){
		assertFalse(campo.isMarcado());
		}
	
	@Test
	void testeAlternadoMarcacao() {
		campo.alternarMarcado();
		assertTrue(campo.isMarcado());
	}
	
	@Test
	void testeAlternarMarcadoDuasChamadas() {
		campo.alternarMarcado();
		campo.alternarMarcado();
		assertFalse(campo.isMarcado());
	}
	
	
	//Abrir()
	@Test
	void testeAbrirNaoMinadoNaoMarcado() {
		assertTrue(campo.abrir());
	}
	
	@Test
	void testeAbrirNaominadoMacado() {
		campo.alternarMarcado();
		assertFalse(campo.abrir());
	}
	
	@Test
	void testeAbrirMinadoMarcado(){
		campo.alternarMarcado();
		campo.minar();
		assertFalse(campo.abrir());
	}
	
	@Test
	void testeAbrirMinadoNaoMarcado(){
		campo.minar();
		
		assertThrows(ExplosaoException.class, () -> {
			campo.abrir();
		});
			
	}
	
	@Test
	void testeAbrirComVizinhos(){
		Campo campo11 = new Campo(1,1);
		Campo campo12 = new Campo(1,1);
		campo12.minar();
		
		Campo campo22 = new Campo(2,2);
		campo22.adiconarVizinho(campo11);
		campo22.adiconarVizinho(campo12);
		
		campo.adiconarVizinho(campo22);
		campo.abrir();
		assertTrue(campo22.isAberto() && campo11
				.isFechado() );
	}

	@Test
	void reiniciou() {
		campo.reiniciar();
	}
	
	@Test
	void mostrarCondicaoPosicao() {
		Campo posicao1 = new Campo(1,1);
		Campo posicao2 = new Campo(1,2);
		Campo posicao3 = new Campo(2,1);
		
		posicao1.adiconarVizinho(posicao2);
		posicao1.adiconarVizinho(posicao3);
		
		posicao2.minar();
		posicao2.toString();
		
	}
	
	
}


