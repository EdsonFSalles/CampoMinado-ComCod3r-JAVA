package br.com.projetoCod3r.cm.modelo;

import java.util.ArrayList;
import java.util.List;

import br.com.projetoCod3r.cm.excecoes.ExplosaoException;

public class Campo extends ExplosaoException{
	
	private final int linha;
	private final int coluna;
	
	private boolean minado;
	private boolean marcado;
	private boolean aberto;
	
	private List<Campo> vizinhos = new ArrayList<>();	
	
	Campo (int linha, int coluna){
		this.linha = linha;
		this.coluna = coluna;
		
	}
	
	boolean adiconarVizinho(Campo Vizinho) {
		boolean linhaDiferente = linha != Vizinho.linha;
		boolean colunaDiferente = coluna != Vizinho.coluna;
		boolean diagonal = linhaDiferente && colunaDiferente;
		
		int deltaLinha = Math.abs(linha - Vizinho.linha);
		int deltaColuna = Math.abs(coluna - Vizinho.coluna);
		int deltaGeral = deltaLinha + deltaColuna;
		
		if(deltaGeral == 1 && !diagonal) {
			vizinhos.add(Vizinho);
			return true;
		}else if(deltaGeral == 2 && diagonal) {
			vizinhos.add(Vizinho);			
			return true;
		}else {
			return false;
		}
	}
	
	void alternarMarcado() {
		if(!aberto) {
			marcado = !marcado;
		}
	}
	/**
	 * @param  Caso esteja minado, o jogo chegará ao fim
	 * @return
	 * @throws ExplosaoException para 'minado'
	 * 
	 * */
	boolean abrir(){
		if(!marcado == !aberto) {
			aberto = true;
			
			if(minado) {
				throw new ExplosaoException();
			}
			
			if(vizinhancaSegura()){
				vizinhos.forEach(v -> v.abrir());
			}
			 return true;
		}else {
		    return false;
		}
	}

	boolean vizinhancaSegura() {//vizinhança segura
		return vizinhos.stream().noneMatch( s -> s.minado);
	}
	
	void minar() {
		minado = true;
	}
	
	public boolean isMinado() {
		return minado;
	}
	
	public boolean isMarcado(){
		return marcado;
	}
	
	
	
	void setAberto(boolean aberto) {
		this.aberto = aberto;
	}

	public boolean isAberto(){
		return aberto;
	}
	
	public boolean isFechado(){
		return !isAberto();
	}

	public int getLinha() {
		return linha;
	}

	public int getColuna() {
		return coluna;
	}

	boolean objetivoAlcancado(){
		boolean desvendado = !minado && aberto;
		boolean protegido = !minado && marcado;
		return desvendado || protegido;
	}
	
	long minasNaVizinhanca(){
		return vizinhos.stream().filter(v -> v.minado).count();
	}
	
	void reiniciar() {
		aberto = false;
		minado = false;
		marcado = false;
	}
	
	public String toString() {
		if(marcado) {
			return "x";
		}else if(aberto && minado) {
			return "*";
		}else if(aberto && minasNaVizinhanca() > 0) {
			return Long.toString(minasNaVizinhanca());
		}else if(aberto) {
			return " ";
		}else {
			return "?";
		}
		
		
		
		
	}
		
}
