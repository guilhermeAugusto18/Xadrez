package xadrez_Dao;

import xadrez_modelo.Corpeça;
import xadrez_modelo.Peça;
import xadrez_modelo.Tabuleiro;
import xadrez_modelo.Posição;
import xadrez_modelo.Rei;

import java.util.ArrayList;
import java.util.List;

/**classe responsavel por aplicar a logica do jogo.
 * @author guilherme augusto
 * 
 */
public class Logica_jogo {
	private Boolean turnobranco = true;
	private Tabuleiro tabuleiro;
	private Posição pos_selecionada;
	
	public Logica_jogo() {
		this.tabuleiro = new Tabuleiro();
	}
	/**
	 * realiza a jogada de um jogador. desde que seja um movimento legal
	 * @param inicio: utilizado varias vezes, indica uma posição inicial de uma peça no tabuleiro
	 * @param fim: utilizado varias vezes indica uma posição destino de uma peça no tabuleiro
	 * @return
	 */
	public Boolean jogada(Posição inicio, Posição fim) {
		Peça jogada = tabuleiro.getpeça(inicio.getLinha(), inicio.getColuna());
		if (jogada == null || jogada.getpeçacor() != (turnobranco ? Corpeça.WHITE : Corpeça.BLACK)) {
			return false;
		}
		if (isintabuleiro(fim) && jogada.movlegal(fim, tabuleiro.gettabuleiro())) {
			tabuleiro.movimento(inicio, fim);
			turnobranco = !turnobranco;
			return true;
		}
		return false;
	}
	/**procura o rei do adversario no tabuleiro e verifica se a jogada anterior o poe em cheque.
	 * 
	 * @param correi: cor da peça reiS
	 * @return
	 */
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
	/**metodo usado para procurar o rei no tabuleiro
	 * 
	 * @param cor (auto-explicatorio)
	 * @return
	 */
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
	/**
	 * verifica se uma peça esta dentro do tabuleiro. usada para impedir jogadas fora da matriz.
	 * @param posição: indica uma posição especifica dentro do tabuleiro, utilizado varias vezes na classe.
	 * @return
	 */
	public Boolean isintabuleiro(Posição posição) {
		return posição.getLinha() >= 0 && posição.getLinha() < tabuleiro.gettabuleiro().length && posição.getColuna() >= 0 && posição.getColuna() < tabuleiro.gettabuleiro()[0].length;
	}
	/**metodo usado para verificar se o rei esta em cheque.
	 * 
	 * @param correi
	 * @param inicio
	 * @param destino
	 * @return
	 */
	public Boolean seracheck(Corpeça correi, Posição inicio, Posição destino) {
		Peça temp = tabuleiro.getpeça(destino.getLinha(), destino.getColuna());
		tabuleiro.setpeça(destino.getLinha(), destino.getColuna(), tabuleiro.getpeça(inicio.getLinha(), inicio.getColuna()));
		tabuleiro.setpeça(inicio.getLinha(), inicio.getColuna(), null);
		Boolean emcheck = check(correi);
		
		tabuleiro.setpeça(inicio.getLinha(), inicio.getColuna(), tabuleiro.getpeça(destino.getLinha(), destino.getColuna()));
		tabuleiro.setpeça(destino.getLinha(), destino.getColuna(), temp);
		
		return emcheck;
	}
	/**metodo usado para verificar se ocorreu um chequemate.
	 * 
	 * @param correi
	 * @return
	 */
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
	/**reinicia o tabuleiro.
	 * 
	 */
	public void reset() {
		this.tabuleiro = new Tabuleiro();
		this.turnobranco = true;
	}
	/**pega a cor do jogador atual.
	 * 
	 * @return
	 */
	public Corpeça cor_jogador_atual() {
		return turnobranco ? Corpeça.WHITE : Corpeça.BLACK;
	}
	
	public Boolean esta_selecionado() {
		return pos_selecionada != null;
	}
	/**metodo que trata os cliques do mouse nas peças que o jogador selecionar.
	 * 
	 * @param linha do tabuleiro
	 * @param coluna do tabuleiro
	 * @return
	 */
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
	/**metodo que cria uma lista com os movimentos legais de cada peça no tabuleiro
	 * 
	 * @param posição
	 * @return
	 */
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
	/**metodo que realiza movimentos em linha para o bispo, torre, cavaleiro e rainha.
	 * 
	 * @param posição
	 * @param direcao de uma peça
	 * @param movs_legais: lista dos movimento legais de uma peça.
	 */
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
	/**metodo que implementa movimentos de um quadrado para o rei
	 * 
	 * @param posição
	 * @param mov: peça a ser movimentada.
	 * @param movs_legais
	 */
	private void movs_unicos(Posição posição, int[][] mov, List<Posição> movs_legais) {
		for (int[] m : mov) {
			Posição nova_pos = new Posição(posição.getLinha(), posição.getColuna() + m[1]);
			if(isintabuleiro(nova_pos) && tabuleiro.getpeça(nova_pos.getLinha(), nova_pos.getColuna()) == null || tabuleiro.getpeça(nova_pos.getLinha(), nova_pos.getColuna()).getpeçacor() != tabuleiro.getpeça(posição.getLinha(), posição.getColuna()).getpeçacor()) {
				movs_legais.add(nova_pos);
			}
		}
	}
	/**metodo que implementa os movimentos de um peao.
	 * 
	 * @param posição
	 * @param cor
	 * @param movs_legais
	 */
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
