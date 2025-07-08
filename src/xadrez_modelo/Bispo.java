package xadrez_modelo;

public class Bispo extends Peça{
	public Bispo(Posição posição, Corpeça cor) {
		super(posição, cor);
	}

	public boolean movlegal(Posição nova_pos, Peça[][] tabuleiro) {
		int l_dif = Math.abs(posição.getLinha() - nova_pos.getLinha());
		int c_dif = Math.abs(posição.getColuna() - nova_pos.getColuna());
		if (l_dif != c_dif) {
			return false;
		}
		int l_passos = nova_pos.getLinha() > posição.getLinha() ? 1 : -1;
		int c_passos = nova_pos.getColuna() > posição.getColuna() ? 1 : -1;
		int passos = l_dif - 1;
		
		for (int i = 1; i <= passos; i++) {
			if (tabuleiro[posição.getLinha() + 1 * l_passos][posição.getColuna() + 1 * c_passos] != null) {
				return false;
			}
		}
		
		Peça destino = tabuleiro[nova_pos.getLinha()][nova_pos.getColuna()];
		if (destino == null) {
			return true;
		} else if (destino.getpeçacor() != this.getpeçacor()){
			return true;
		}
  		return false;
	}
	
	

}
