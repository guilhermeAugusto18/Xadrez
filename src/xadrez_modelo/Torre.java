package xadrez_modelo;


/**classe que representa a torre no tabuleiro e implementa a logica de seus movimentos
 * 
 */
public class Torre extends Peça{
	public Torre(Posição posição, Corpeça cor) {
		super(posição, cor);
	}

	
	/**@return retorna um valor bool ditando se o movimento e valido ou nao.
	  * @param nova_pos
	  * @param tabuleiro
	  * 
	  */
	public boolean movlegal(Posição nova_pos, Peça[][] tabuleiro) {
		if (posição.getLinha() == nova_pos.getLinha()) {
			int c_inicio = Math.min(posição.getColuna(), nova_pos.getColuna()) + 1;
			int c_fim = Math.max(posição.getColuna(), nova_pos.getColuna());
			for (int i = c_inicio; i < c_fim; i++) {
				if (tabuleiro[posição.getLinha()][i] != null) {
					return false;
				}
			}
		} else if (posição.getColuna() == nova_pos.getColuna()) {
			int l_inicio = Math.min(posição.getLinha(), nova_pos.getLinha() + 1);
			int l_fim = Math.max(posição.getLinha(), nova_pos.getLinha());
			for (int i = l_inicio; i < l_fim; i++) {
				if (tabuleiro[i][posição.getLinha()] != null) {
					return false;
				}
			}
		} else {
			return false;
		}
		
		Peça destino = tabuleiro[nova_pos.getLinha()][nova_pos.getColuna()];
		if (destino == null) {
			return true;
		} else if (destino.getpeçacor() != this.getpeçacor()) {
			return true;
		}
		return false;
	}
	

}
