package xadrez_view;

import javax.swing.*;
import java.awt.*;

public class Xadrez_componente extends JButton{
	private int linha;
	private int coluna;
	
	public Xadrez_componente(int linha, int coluna) {
		this.linha = linha;
		this.coluna = coluna;
		init_botao();
	}
	
	private void init_botao() {
		setPreferredSize(new Dimension(64, 64));
		if ((linha + coluna) % 2 == 0) {
			setBackground(Color.LIGHT_GRAY);
		} else {
			setBackground(Color.DARK_GRAY);
		}
		
		setHorizontalAlignment(SwingConstants.CENTER);
		setVerticalAlignment(SwingConstants.CENTER);
		setFont(new Font("Serif", Font.BOLD, 30));
	}
	
	public void set_simbolo(String simbolo, Color cor) {
		this.setText(simbolo);
		this.setForeground(cor);
	}
	
	public void cleartext() {
		this.setText("");
	}
		
}
