package xadrez_modelo;

public abstract class Peça {
	
	protected Posição posição;
	protected Corpeça cor;
	
	public Peça(Posição posição, Corpeça cor) {
		this.posição = posição;
		this.cor = cor;
	}
	
	public Corpeça getpeçacor() {
		return cor;
	}
	
	public Posição getposicao() {
		return posição;
	}
	
	public void setposicao(Posição posição) {
		this.posição = posição;	
	}
	
	public abstract boolean movlegal (Posição nova_pos, Peça[][] tabuleiro);
		
}
