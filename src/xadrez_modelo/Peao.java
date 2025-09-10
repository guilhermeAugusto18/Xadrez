package xadrez_modelo;


/** classe que representa o peao no tabuleiro e implementa a logica de seus movimentos
 * 
 */
public class Peao extends Peça{
	public Peao (Posição posição, Corpeça cor) {
		super (posição, cor);
	}

	/**@return retorna um valor bool ditando se o movimento e valido ou nao.
	  * @param nova_pos
	  * @param tabuleiro
	  */
	public boolean movlegal(Posição nova_pos, Peça[][] tabuleiro) {
		int frente = cor == Corpeça.WHITE ? -1 : 1;
		int linhadif = ((nova_pos.getLinha() - posição.getLinha()) * frente);
		int coldif = (nova_pos.getColuna() - posição.getColuna());
		if (coldif == 0 && linhadif == 1 && tabuleiro[nova_pos.getLinha()][nova_pos.getColuna()] == null) {
			return true;
		}
		boolean pos_inicial = (cor == Corpeça.WHITE && posição.getLinha() == 6) || (cor == Corpeça.BLACK && posição.getLinha() == 1);
		if (coldif == 0 && linhadif == 2 && pos_inicial && tabuleiro[nova_pos.getLinha()][nova_pos.getColuna()] == null) {
			int linha_meio = posição.getLinha() + frente;
			if (tabuleiro[linha_meio][posição.getColuna()] == null) {
				return true;
			}
		}
		if (Math.abs(coldif) == 1 && linhadif == 1 && tabuleiro[nova_pos.getLinha()][nova_pos.getColuna()] != null && tabuleiro[nova_pos.getLinha()][nova_pos.getColuna()].cor != this.cor) {
			return true;
		}
		return false;
	}

}
