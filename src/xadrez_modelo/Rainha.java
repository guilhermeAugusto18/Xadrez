package xadrez_modelo;

/**classe que representa a rainha no tabuleiro e implementa a logica de seus movimentos
 * 
 */

public class Rainha extends Peça{
	public Rainha(Posição posição, Corpeça cor) {
		super(posição, cor);
	}
	
	/**@return retorna um valor bool ditando se o movimento e valido ou nao.
	  * @param nova_pos
	  * @param tabuleiro
	  */

	public boolean movlegal(Posição nova_pos, Peça[][] tabuleiro) {
		if (nova_pos.equals(this.posição)) {
			return false;
		}
		
		int l_dif = Math.abs(nova_pos.getLinha() - this.posição.getLinha());
		int c_dif = Math.abs(nova_pos.getColuna() - this.posição.getColuna());
		Boolean linhareta = this.posição.getLinha() == nova_pos.getLinha();
		Boolean diagonal = l_dif == c_dif;
		
		if (!linhareta && !diagonal) {
			return false;
		}
		
		int lin_direcao = Integer.compare(nova_pos.getLinha(), this.posição.getLinha());
		int col_direcao = Integer.compare(nova_pos.getColuna(), this.posição.getColuna());
		
		int lin_atual = this.posição.getLinha() + lin_direcao;
		int col_atual = this.posição.getColuna() + col_direcao;
		while (lin_atual != nova_pos.getLinha() || col_atual != nova_pos.getColuna()) {
			if (tabuleiro[lin_atual][col_atual] != null) {
				return false;
			}
			lin_atual += lin_direcao;
			col_atual += col_direcao;
		}
		
		Peça alvo = tabuleiro[nova_pos.getLinha()][nova_pos.getColuna()];
		return alvo == null || alvo.getpeçacor() != this.getpeçacor();
	}
	

}
