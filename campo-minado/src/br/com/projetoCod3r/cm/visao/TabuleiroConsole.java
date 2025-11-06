package br.com.projetoCod3r.cm.visao;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

import br.com.projetoCod3r.cm.excecoes.ExplosaoException;
import br.com.projetoCod3r.cm.excecoes.SairException;
import br.com.projetoCod3r.cm.modelo.Tabuleiro;

public class TabuleiroConsole {
	private Tabuleiro tabuleiro;
	private Scanner entrada = new Scanner(System.in);
	
	
	public TabuleiroConsole(Tabuleiro tabuleiro) {
		this.tabuleiro = tabuleiro;
		
		executarJogo();
	}

	private void executarJogo() {
		try {
			boolean continuar = true;
			
			while(continuar) {
				cicloDoJogo();
				
				System.out.println("Quer continuar jogando? (S/n)");
			   String Resposta = entrada.nextLine();
				
				if("n".equalsIgnoreCase(Resposta)) {
					continuar = false;
				}else {
					tabuleiro.reiniciar();
				}
				
			}
			
		}catch(SairException e){
			System.out.println("Tchau!!");
		}finally{
			entrada.close();
		}
		
		
	}

	private void cicloDoJogo() {
		try {
			while(!tabuleiro.objetivoAlcancado()) {
				System.out.println(tabuleiro);
				
				String digitado = CapturarValorDigitado("Didite (x ,y): ");
				Iterator<Integer> xy = Arrays.stream(digitado.split(",")).map(e -> Integer.parseInt(e)).iterator();
				
				digitado = CapturarValorDigitado("1 - Abrir \n2 - (Des)Marcar: ");
				
				if("1".equals(digitado)) {
					tabuleiro.abrir(xy.next(), xy.next());
					}else if("2".equals(digitado)) {
						tabuleiro.alternarMarcado(xy.next(), xy.next());
					}
			}
			System.out.println(tabuleiro);
			System.out.println("Você ganhou!");
		}catch(ExplosaoException e){
			System.out.println(tabuleiro);
			System.out.println("Você perdeu!");
		}
		
	}
	
	private String CapturarValorDigitado(String texto) {
		System.out.println(texto);
		String digitado = entrada.nextLine();
		
		if("Sair".equalsIgnoreCase(digitado)) {
			throw new SairException();		}
		return digitado;
	}
}
