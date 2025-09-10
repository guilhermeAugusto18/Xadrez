package xadrez_modelo;

/**
 *  esta e a classe abstrata peça, da qual todas as classes representando as peças de xadrez herdam.
 *  possui os atributos posição (Posição(objeto) e corpeça(cor) e um metodo booleano abstrato movlegal para verificar se um movimento de uma peça e legal
 */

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
