package xadrez_view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

import xadrez_modelo.Peça;
import xadrez_modelo.Corpeça;
import xadrez_modelo.Posição;
import xadrez_modelo.Tabuleiro;
import xadrez_modelo.Rei;
import xadrez_modelo.Torre;
import xadrez_modelo.Cavaleiro;
import xadrez_modelo.Peao;
import xadrez_modelo.Rainha;
import xadrez_modelo.Bispo;
import xadrez_Dao.Logica_jogo;
import xadrez_view.Xadrez_componente;

/**@author guilherme augusto
 * classe que implementa o metodo main do jogo e sua interface.
 */
public class XadrezGUI extends JFrame{
	/**instancia o objeto jogo da classe logica_jogo, uma matriz de botoes para criar a interface grafica e um hashmap de peças com um unicode que ira representar seus icones dentro do jogo.
	 * 
	 */
	private final Xadrez_componente[][] squares = new Xadrez_componente[8][8];
	private final Logica_jogo jogo = new Logica_jogo();
	private final Map<Class<? extends Peça>, String> mapa_peça = new HashMap<>() {
		{
		put(Peao.class, "\u265F");
		put(Torre.class, "\u265C");
		put(Bispo.class, "\u265D");
		put(Cavaleiro.class, "\u265E");
		put(Rei.class, "\u265B");
		put(Rainha.class, "\u265A");
		}
	};
	
	public XadrezGUI() {
		setTitle("jogo de xadrez");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new GridLayout(8,8));
		inicializar_tab();
		addreset();
		pack();
		setVisible(true);
	}
	/**inicializa o tabuleiro e a interface grafica.
	 * 
	 */
	private void inicializar_tab() {
		for (int l = 0; l < squares.length; l++) {
			for (int c = 0; c < squares[l].length; c++) {
				final int finallinha = l;
				final int finalcoluna = c;
				Xadrez_componente square = new Xadrez_componente(l, c);
				square.addMouseListener(new MouseAdapter() {
					public void mouseClicked(MouseEvent e) {
						manusear_cliques(finallinha, finalcoluna);
					}	
				});
				add(square);
				squares[l][c] = square;
			}
		}
		atualizar_tab();
	}
	/**atualiza o estado de jogo.
	 * 
	 */
	private void atualizar_tab() {
		Tabuleiro tabuleiro = jogo.gettab();
		for (int l = 0; l < 8; l++) {
			for (int c = 0; c < 8; c++) {
				Peça peça = tabuleiro.getpeça(l, c);
				if (peça != null) {
					String simbolo = mapa_peça.get(peça.getClass());
					Color cor = (peça.getpeçacor() == Corpeça.WHITE) ? Color.white : Color.BLACK;
					squares[l][c].set_simbolo(simbolo, cor);
				} else {
					squares[l][c].cleartext();
				}
			}
		}
	}
	/**metodo que realiza mudanças no tabuleiro apos cada jogada dos jogadore e trata os cliques na interface.
	 * 
	 * @param lin
	 * @param col
	 */
	private void manusear_cliques(int lin, int col) {
		Boolean destaque = jogo.tratarclique(lin, col);
		limpar_destaque();
		if (destaque) {
			atualizar_tab();
			estado_jogo();
			game_over();
		} else if (jogo.esta_selecionado()) {
			destacar_mov_validos(new Posição(lin, col));
		}
		atualizar_tab();
	}
	/**representa o estado de jogo.
	 * 
	 */
	private void estado_jogo() {
		Corpeça jogador = jogo.cor_jogador_atual();
		Boolean check = jogo.check(jogador);
		if (check) {
			JOptionPane.showMessageDialog(this, jogador + "esta em cheque");
		}
	}
	/**destaca os movimentos possiveis de uma peça
	 * 
	 * @param posição
	 */
	private void destacar_mov_validos(Posição posição) {
		List<Posição> movs_legais = jogo.get_movimentos_legais(posição);
		for (Posição mov: movs_legais) {
			squares[mov.getLinha()][mov.getColuna()].setBackground(Color.GREEN);
		}
	}
	/**auto-explicatorio
	 * 
	 */
	private void limpar_destaque() {
		for (int l = 0; l < 8; l++) {
			for (int c = 0; c < 8; c++) {
				squares[l][c].setBackground((l + c) % 2 == 0 ? Color.LIGHT_GRAY : Color.DARK_GRAY);
			}
		}
	}
	/**adiciona um menu com a opção de reiniciar o jogo.
	 * 
	 */
	private void addreset() {
		JMenuBar MenuBar = new JMenuBar();
		JMenu jogoMenu = new JMenu("jogo");
		JMenuItem reset = new JMenuItem("reset");
		reset.addActionListener(e -> reset());
		jogoMenu.add(reset);
		MenuBar.add(jogoMenu);
		setJMenuBar(MenuBar);
	}
	/*reinicia o jogo*/
	private void reset() {
		jogo.reset();
		atualizar_tab();
	}
	/**verifica se ocorreu um chequemate e encerra o jogo.
	 * 
	 */
	private void game_over() {
		if (jogo.checkmate(jogo.cor_jogador_atual())) {
			int resposta = JOptionPane.showConfirmDialog(this, "checkmate, quer jogar denovo?", "game over",  JOptionPane.YES_NO_OPTION);{
				if (resposta == JOptionPane.YES_OPTION) {
					reset();
				} else { System.exit(0);
			}
			}
		}
	}


	public static void main(String[] args) {
		SwingUtilities.invokeLater(XadrezGUI::new);

	}

}
