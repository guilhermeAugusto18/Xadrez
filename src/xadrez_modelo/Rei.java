package xadrez_modelo;

/**classe que representa o rei no tabuleiro e implementa a logica de seus movimentos
 * 
 */

public class Rei extends Peça{
	public Rei(Posição posição, Corpeça cor) {
		super(posição, cor);
	}
	/**@return retorna um valor bool ditando se o movimento e valido ou nao.
	  * @param nova_pos
	  * @param tabuleiro
	  */
	public boolean movlegal(Posição nova_pos, Peça[][] tabuleiro) {
		
		int l_dif = Math.abs(nova_pos.getLinha() - this.posição.getLinha());
		int c_dif = Math.abs(nova_pos.getColuna() - this.posição.getColuna());
		Boolean um_quadrado = l_dif <= 1 && c_dif <= 1 && !(l_dif == 0 && c_dif == 0);
		if (!um_quadrado) {
			return false;
		}
		
		Peça destino = tabuleiro[nova_pos.getLinha()][nova_pos.getColuna()];
		
		return destino == null || destino.getpeçacor() != this.getpeçacor();
	}
	
	

}
