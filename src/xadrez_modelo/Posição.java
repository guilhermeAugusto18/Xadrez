package xadrez_modelo;

/** objeto membro da classe peça usado para pegar as coordenadas da peça no tabuleiro.
 * 
 */

public class Posição {
	private int linha;
	private int coluna;
	
	public Posição (int coluna, int linha) {
		this.coluna = coluna;
		this.linha = linha;
	}

	public int getLinha() {
		return linha;
	}

	public void setLinha(int linha) {
		this.linha = linha;
	}

	public int getColuna() {
		return coluna;
	}

	public void setColuna(int coluna) {
		this.coluna = coluna;
	}
	
	

}
