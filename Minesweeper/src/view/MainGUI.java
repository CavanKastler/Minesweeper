package view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;

import model.MinesweeperEasy;
import model.MinesweeperHard;
import model.MinesweeperMedium;
import model.Cell;

public class MainGUI extends JFrame implements MouseListener, ItemListener {

	private static final long serialVersionUID = 1L;

	private MinesweeperEasy easyGame = MinesweeperEasy.getInstance();
	private MinesweeperMedium medGame = MinesweeperMedium.getInstance();
	private MinesweeperHard hardGame = MinesweeperHard.getInstance();
	//private MinesweeperCustom cusGame = MinesweeperCustom.getInstance();
	
	JPanel gameCards;
	JPanel easyPanel;
	JPanel medPanel;
	JPanel hardPanel;
	JPanel customPanel;
	String[] difficulties = {"Easy", "Medium", "Hard", "Custom"};
	JPanel topRowPanel;
	JComboBox<String> diffSelect;
	
	
	public MainGUI() {
		setTitle("Minesweeper");
		setLocation(300, 10);
		setSize(1000, 850);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		this.setLayout(new BorderLayout());
		topRowPanel = new JPanel(new BorderLayout());
		diffSelect = new JComboBox<>(difficulties);
		gameCards = new JPanel(new CardLayout());
		easyPanel = new JPanel(new GridLayout(MinesweeperEasy.y, MinesweeperEasy.x));
		medPanel = new JPanel(new GridLayout(MinesweeperMedium.y, MinesweeperMedium.x));
		hardPanel = new JPanel(new GridLayout(MinesweeperHard.y, MinesweeperHard.x));
		//customPanel = new JPanel(new GridLayout(cusGame.getY(), cusGame.getX()));
		
		gameCards.add(easyPanel, "Easy");
		gameCards.add(medPanel, "Medium");
		gameCards.add(hardPanel, "Hard");
		//gameCards.add(customPanel, "Custom");
		
		diffSelect.addItemListener(this);
		
		for (ArrayList<Cell> list : easyGame.getBoard()) {
			for (Cell c : list) {
				easyPanel.add(c);
				c.addMouseListener(this);
				c.repaint();
			}
		}
		
		for (ArrayList<Cell> list : medGame.getBoard()) {
			for (Cell c : list) {
				medPanel.add(c);
				c.addMouseListener(this);
				c.repaint();
			}
		}
		
		for (ArrayList<Cell> list : hardGame.getBoard()) {
			for (Cell c : list) {
				hardPanel.add(c);
				c.addMouseListener(this);
				c.repaint();
			}
		}
		
//		for (ArrayList<Cell> list : easyGame.getBoard()) {
//			for (Cell c : list) {
//				boardPanel.add(c);
//				c.addMouseListener(this);
//				c.setVisible(true);
//			}
//		}
		
		this.add(gameCards, BorderLayout.CENTER);
		topRowPanel.add(diffSelect, BorderLayout.WEST);
		this.add(topRowPanel, BorderLayout.NORTH);
		setVisible(true);
	}
	
	private void resetPanel(JPanel p, ArrayList<ArrayList<Cell>> board) {
		p.removeAll();
		for (ArrayList<Cell> list : board) {
			for (Cell c : list) {
				p.add(c);
				c.repaint();
			}
		}
		p.revalidate();
		p.repaint();
		gameCards.revalidate();
		gameCards.repaint();
		this.revalidate();
		this.repaint();
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO 
	}

	@Override
	public void mousePressed(MouseEvent e) {
		if (!(e.getSource() instanceof JButton)) return;
		if (e.getSource() instanceof Cell) {
			Cell cell = (Cell)e.getSource();
			switch ((String)diffSelect.getSelectedItem()) {
			case "Easy":
				if (e.getButton() == MouseEvent.BUTTON1) {
					easyGame.onClick(cell);
					if (easyGame.isLoss()) {
						easyGame.resetManager();
						//resetPanel(easyPanel, easyGame.getBoard());
					}
				}
				if (e.getButton() == MouseEvent.BUTTON3) {
					easyGame.onRightClick(cell);
				}
				break;
			case "Medium":
				if (e.getButton() == MouseEvent.BUTTON1) {
					medGame.onClick(cell);
					if (medGame.isLoss())
						medGame.resetManager();
				}
				if (e.getButton() == MouseEvent.BUTTON3) {
					medGame.onRightClick(cell);
				}
				break;
			case "Hard":
				if (e.getButton() == MouseEvent.BUTTON1) {
					hardGame.onClick(cell);
					if (hardGame.isLoss())
						hardGame.resetManager();
				}
				if (e.getButton() == MouseEvent.BUTTON3) {
					hardGame.onRightClick(cell);
				}
				break;
			default:
				throw new IllegalArgumentException("Invalid selection.");
			}
			
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void itemStateChanged(ItemEvent e) {
		CardLayout cl = (CardLayout)(gameCards.getLayout());
	    easyGame.resetManager();
		resetPanel(easyPanel, easyGame.getBoard());
	    medGame.resetManager();
		resetPanel(medPanel, medGame.getBoard());
	    hardGame.resetManager();
		resetPanel(hardPanel, hardGame.getBoard());
	    //customGame.resetManager();
		cl.show(gameCards, (String)e.getItem());
	}

	public static void main(String[] args) {
		new MainGUI();
	}

}
