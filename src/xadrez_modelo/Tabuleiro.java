package xadrez_modelo;

/**uma classe contendo a matriz de peças que ira representar o jogo de xadrez 
 * 
 */

public class Tabuleiro {
	private Peça[][] tabuleiro;

	public Tabuleiro() {
		this.tabuleiro = new Peça[8][8];
		setup_tab();
	}
	
	public Peça[][] gettabuleiro(){
		return tabuleiro;
	}
	
	public Peça getpeça(int lin, int col) {
		return tabuleiro[lin][col];
	}
	
	public void setpeça(int lin, int col, Peça peça) {
		tabuleiro[lin][col] = peça;
		if (peça != null) {
			peça.setposicao(new Posição(lin, col));
		}
	}
	
	/**instancia a configuração inicial do tabuleiro
	 * 
	 */
	
	private void setup_tab() {
		tabuleiro[0][0] = new Torre(new Posição(0,0), Corpeça.BLACK);
		tabuleiro[0][7] = new Torre(new Posição(0,7), Corpeça.BLACK);
		tabuleiro[7][0] = new Torre(new Posição(7,0), Corpeça.WHITE);
		tabuleiro[7][7] = new Torre(new Posição(7,7), Corpeça.WHITE);
		tabuleiro[0][1] = new Cavaleiro(new Posição(0,1), Corpeça.BLACK);
		tabuleiro[0][6] = new Cavaleiro(new Posição(0,6), Corpeça.BLACK);
		tabuleiro[7][1] = new Cavaleiro(new Posição(7,1), Corpeça.WHITE);
		tabuleiro[7][6] = new Cavaleiro(new Posição(7,6), Corpeça.WHITE);
		tabuleiro[0][2] = new Bispo(new Posição(0,2), Corpeça.BLACK);
		tabuleiro[0][5] = new Bispo(new Posição(0,5), Corpeça.BLACK);
		tabuleiro[7][2] = new Bispo(new Posição(7,2), Corpeça.WHITE);
		tabuleiro[7][5] = new Bispo(new Posição(7,5), Corpeça.WHITE);
		tabuleiro[0][3] = new Rainha(new Posição(0,3), Corpeça.BLACK);
		tabuleiro[7][3] = new Rainha(new Posição(7,3), Corpeça.WHITE);
		tabuleiro[0][4] = new Rei(new Posição(0,4), Corpeça.BLACK);
		tabuleiro[7][4] = new Rei(new Posição(7,4), Corpeça.WHITE);
		
		for (int i = 0; i < 8; i++) {
			tabuleiro[1][i] = new Peao(new Posição(1,i), Corpeça.BLACK);
			tabuleiro[6][i] = new Peao(new Posição(6,i), Corpeça.WHITE);
		}
	}
	/**realiza os movimentos das peças dentro do jogo.
	 * 
	 * @param inicio
	 * @param fim
	 */
	public void movimento (Posição inicio, Posição fim) {
		if (tabuleiro[inicio.getLinha()][inicio.getColuna()] != null && tabuleiro[inicio.getLinha()][inicio.getColuna()].movlegal(fim, tabuleiro)) {
			tabuleiro[fim.getLinha()][fim.getColuna()] = tabuleiro[inicio.getLinha()][inicio.getColuna()];
			tabuleiro[fim.getLinha()][fim.getColuna()].setposicao(fim);
			tabuleiro[inicio.getLinha()][inicio.getColuna()] = null;
		}
		
	}

}
