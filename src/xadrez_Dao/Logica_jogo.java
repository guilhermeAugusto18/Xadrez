package xadrez_Dao;

import xadrez_modelo.Corpeça;
import xadrez_modelo.Peça;
import xadrez_modelo.Tabuleiro;
import xadrez_modelo.Posição;
import xadrez_modelo.Rei;

import java.util.ArrayList;
import java.util.List;


public class Logica_jogo {
	private Boolean turnobranco = true;
	private Tabuleiro tabuleiro;
	private Posição pos_selecionada;
	
	public Logica_jogo() {
		this.tabuleiro = new Tabuleiro();
	}
	
	public Boolean jogada(Posição inicio, Posição fim) {
		Peça jogada = tabuleiro.getpeça(inicio.getLinha(), inicio.getColuna());
		if (jogada == null || jogada.getpeçacor() != (turnobranco ? Corpeça.WHITE : Corpeça.BLACK)) {
			return false;
		}
		if (jogada.movlegal(fim, tabuleiro.gettabuleiro())) {
			tabuleiro.movimento(inicio, fim);
			turnobranco = !turnobranco;
			return true;
		}
		return false;
	}
	
	public boolean check(Corpeça correi) {
		Posição p_rei = acharrei(correi);
		for (int l = 0; l < tabuleiro.gettabuleiro().length; l++) {
			for (int c = 0; c < tabuleiro.gettabuleiro()[l].length; c++){
				Peça peça = tabuleiro.getpeça(l, c);
				if (peça != null && peça.getpeçacor() != correi) {
					if (peça.movlegal(p_rei, tabuleiro.gettabuleiro())) {
						return true;
					}
				}
			}
		}
		return false;
	}
	
	public Posição acharrei(Corpeça cor) {
		for (int l = 0; l < tabuleiro.gettabuleiro().length; l++) {
			for (int c = 0; c < tabuleiro.gettabuleiro()[l].length; c++) {
				Peça peça = tabuleiro.getpeça(l, c);
				if (peça instanceof Rei && peça.getpeçacor() == cor) {
					return new Posição(l,c);
				}
			}
		}
		throw new RuntimeException("rei sumido?!");
	}
	
	public Boolean isintabuleiro(Posição posição) {
		return posição.getLinha() >= 0 && posição.getLinha() < tabuleiro.gettabuleiro().length && posição.getColuna() >= 0 && posição.getColuna() < tabuleiro.gettabuleiro()[0].length;
	}
	
	public Boolean seracheck(Corpeça correi, Posição inicio, Posição destino) {
		Peça temp = tabuleiro.getpeça(destino.getLinha(), destino.getColuna());
		tabuleiro.setpeça(destino.getLinha(), destino.getColuna(), tabuleiro.getpeça(inicio.getLinha(), inicio.getColuna()));
		tabuleiro.setpeça(inicio.getLinha(), inicio.getColuna(), null);
		Boolean emcheck = check(correi);
		
		tabuleiro.setpeça(inicio.getLinha(), inicio.getColuna(), tabuleiro.getpeça(destino.getLinha(), destino.getColuna()));
		tabuleiro.setpeça(destino.getLinha(), destino.getColuna(), temp);
		
		return emcheck;
	}
	
	public boolean checkmate (Corpeça correi) {
		if (!check(correi)) {
			return false;
		}
		Posição p_rei = acharrei(correi);
		Rei rei = (Rei) tabuleiro.getpeça(p_rei.getLinha(), p_rei.getColuna());
		for (int l = -1; l <= 1; l++) {
			for (int c = -1; c <= 1; c++) {
				if (l == 0 && c == 0) {
					continue;
				}
				Posição nova_pos = new Posição(p_rei.getLinha() + l, p_rei.getColuna() + c);
				if (isintabuleiro(nova_pos) && rei.movlegal(nova_pos, tabuleiro.gettabuleiro()) && !seracheck(correi, p_rei, nova_pos)) {
					return false;
				}
			}
		}
		return true;
		
	}
	
	public Tabuleiro gettab() {
		return this.tabuleiro;
	}
	
	public void reset() {
		this.tabuleiro = new Tabuleiro();
		this.turnobranco = true;
	}
	
	public Corpeça cor_jogador_atual() {
		return turnobranco ? Corpeça.WHITE : Corpeça.BLACK;
	}
	
	public Boolean esta_selecionado() {
		return pos_selecionada != null;
	}
	
	public boolean tratarclique(int linha, int coluna) {
		if (pos_selecionada == null) {
			Peça peca_selecionada = tabuleiro.getpeça(linha, coluna);
			if (peca_selecionada != null && peca_selecionada.getpeçacor() == (turnobranco ? Corpeça.WHITE : Corpeça.BLACK)) {
				pos_selecionada = new Posição(linha, coluna);
				return false;
			}
		}
		else {
			Boolean jogada_feita = jogada(pos_selecionada, new Posição(linha,coluna));
			pos_selecionada = null;
			return jogada_feita;
		}
		return false;
	}
	
	public List<Posição> get_movimentos_legais(Posição posição){
		Peça peça_selecionada = tabuleiro.getpeça(posição.getLinha(), posição.getColuna());
		if (peça_selecionada == null) {
			return new ArrayList<>();
		}
		List<Posição> movs_legais = new ArrayList<>();
		switch (peça_selecionada.getClass().getSimpleName()) {
		case "Peao":
			movs_peao(posição, peça_selecionada.getpeçacor(), movs_legais);
			break;
		case "Torre":
			movs_linha(posição, new int[][] {{1, 0},{-1, 0},{0, 1},{0, -1}}, movs_legais);
			break;
		case "Cavaleiro":
			movs_unicos(posição, new int[][] {{2, 1},{2, -1},{-2, 1},{-2, -1},{1, 2},{-1, 2},{1, -2},{-1, -2}}, movs_legais);
			break;
		case "Bispo":
			movs_linha(posição, new int[][] {{1, 1},{-1, -1},{1, -1},{-1,1}}, movs_legais);
			break;
		case "Rainha":
			movs_linha(posição, new int[][] {{1, 0},{-1, 0},{0, 1},{0, -1},{1, 1},{-1, -1},{1, -1},{-1, 1}}, movs_legais);
			break;
		case "Rei":
			movs_unicos(posição, new int[][] {{1, 0},{-1, 0},{0, 1},{0, -1},{1, 1},{-1, -1},{1, -1},{-1, 1}}, movs_legais);
			break;
		}
		return movs_legais;
		
	}
	
	private void movs_linha(Posição posição, int direcao[][], List<Posição> movs_legais) {
		for (int[] d : direcao) {
			Posição nova_pos = new Posição(posição.getLinha(), posição.getColuna() + d[1]);
			while (isintabuleiro(nova_pos)) {
				if (tabuleiro.getpeça(nova_pos.getLinha(), nova_pos.getColuna()) == null) {
					movs_legais.add(new Posição(nova_pos.getLinha(), nova_pos.getColuna()));
					nova_pos = new Posição(nova_pos.getLinha(), nova_pos.getColuna() + d[1]);
				} else {
					if (tabuleiro.getpeça(nova_pos.getLinha(), nova_pos.getColuna()).getpeçacor() != tabuleiro.getpeça(posição.getLinha(), posição.getColuna()).getpeçacor()) {
						movs_legais.add(nova_pos);
					}
					break;
				}
			}
			
		}
	}
	
	private void movs_unicos(Posição posição, int[][] mov, List<Posição> movs_legais) {
		for (int[] m : mov) {
			Posição nova_pos = new Posição(posição.getLinha(), posição.getColuna() + m[1]);
			if(isintabuleiro(nova_pos) && tabuleiro.getpeça(nova_pos.getLinha(), nova_pos.getColuna()) == null || tabuleiro.getpeça(nova_pos.getLinha(), nova_pos.getColuna()).getpeçacor() != tabuleiro.getpeça(posição.getLinha(), posição.getColuna()).getpeçacor()) {
				movs_legais.add(nova_pos);
			}
		}
	}
	
	private void movs_peao(Posição posição, Corpeça cor, List<Posição> movs_legais) {
		int direcao = cor == Corpeça.WHITE ? -1 : 1;
		Posição nova_pos = new Posição(posição.getLinha() + direcao, posição.getColuna());
		if (isintabuleiro(nova_pos) && tabuleiro.getpeça(nova_pos.getLinha(), nova_pos.getColuna()) == null) {
			movs_legais.add(nova_pos);
		}
		
		if ((cor == Corpeça.WHITE && posição.getLinha() == 6) || (cor == Corpeça.BLACK && posição.getLinha() == 1)) {
			nova_pos = new Posição(posição.getLinha() + 2 * direcao, posição.getColuna());
			Posição intermediaria_pos = new Posição(posição.getLinha() + direcao, posição.getColuna());
			if (isintabuleiro(nova_pos) && tabuleiro.getpeça(nova_pos.getLinha(), nova_pos.getColuna()) == null && tabuleiro.getpeça(intermediaria_pos.getLinha(), intermediaria_pos.getColuna()) == null) {
				movs_legais.add(nova_pos);
			}
		}
		int[] col_captura = {posição.getColuna() - 1, posição.getColuna() + 1};
		for (int c : col_captura) {
			nova_pos = new Posição(posição.getLinha() + direcao, c);
			if (isintabuleiro(nova_pos) && tabuleiro.getpeça(nova_pos.getLinha(), nova_pos.getColuna()) != null && tabuleiro.getpeça(nova_pos.getLinha(), nova_pos.getColuna()).getpeçacor() != cor) {
				movs_legais.add(nova_pos);
			}
				
		}
		
	}

}
