package xadrez_modelo;


public class Cavaleiro extends Peça{
	public Cavaleiro(Posição posição, Corpeça cor) {
		super(posição, cor);
	}

	public boolean movlegal(Posição nova_pos, Peça[][] tabuleiro) {
		if (nova_pos.equals(this.posição)) {
			return false;
		}
		
		int l_dif = Math.abs(this.posição.getLinha() - nova_pos.getLinha());
		int c_dif = Math.abs(this.posição.getColuna() - nova_pos.getColuna());
		Boolean valido = (l_dif == 2 && c_dif == 1 || l_dif == 1 && c_dif == 2 );
		if (!valido) {
			return false;
		}
		Peça alvo = tabuleiro[nova_pos.getLinha()][nova_pos.getColuna()];
		if (alvo == null) {
			return true;
		} else {
			return alvo.getpeçacor() != this.getpeçacor();
		}
	}
	

}
