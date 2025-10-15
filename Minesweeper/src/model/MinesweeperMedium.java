package model;

import java.awt.Color;
import java.util.ArrayList;

public class MinesweeperMedium {

	private static MinesweeperMedium singleton;
	private ArrayList<ArrayList<Cell>> board;
	private ArrayList<Cell> bombs;
	private boolean isLoss;
	public static final int x = 18;
	public static final int y = 14;
	public static final int NUMBOMBS = 40;
	private boolean isFirstClick;
	
	private MinesweeperMedium() {
		isLoss = false;
		isFirstClick = true;
		board = new ArrayList<>();
		bombs = new ArrayList<>();
		fillBoard();
		makeBombs();
	}
	
	public boolean isFirstClick() {
		return isFirstClick;
	}
	
	public static MinesweeperMedium getInstance() {
		if (singleton == null) singleton = new MinesweeperMedium();
		return singleton;
	}
	
	public void resetManager() {
		singleton = new MinesweeperMedium();
	}
	
	public ArrayList<ArrayList<Cell>> getBoard() {
		return board;
	}
	
	private void makeBombs() {
		int hold = NUMBOMBS;
		int randX = (int)Math.round(Math.random() * (x - 1));
		int randY = (int)Math.round(Math.random() * (y - 1));
		while (hold > 0) {
			recursiveBombs(randX, randY);
			hold--;
		}
	}
	
	public boolean isLoss() {
		return isLoss;
	}

	private boolean recursiveBombs(int x, int y) {
		Cell c = board.get(y).get(x);
		if (!c.isBomb) {
			c.isBomb = true;
			bombs.add(c);
			return true;
		}
		int randX = (int)Math.round(Math.random() * (MinesweeperMedium.x - 1));
		int randY = (int)Math.round(Math.random() * (MinesweeperMedium.y - 1));
		return recursiveBombs(randX, randY);
	}

	private void fillBoard() {
		for (int i = 0; i < y; i++) {
			board.add(new ArrayList<>());
			for (int j = 0; j < x; j++) {
				board.get(i).add(new Cell(j, i));
			}
		}
		for (ArrayList<Cell> outerList : board) {
			for (Cell outerCell : outerList) {
				for (ArrayList<Cell> innerList : board) {
					for (Cell innerCell : innerList) {
						outerCell.setAdjCells(innerCell);
					}
				}
			}
		}
	}
	
	public void onClick(Cell clickedCell) {
		clickedCell.onClick(isFirstClick);
		if (isFirstClick && clickedCell.getState() != Cell.UNCLICKED) 
			isFirstClick = false;
		if (clickedCell.getState() == Cell.EXPLODED) {
			isLoss = true;
			onLoss();
		}
	}
	
	private void onLoss() {
		for (ArrayList<Cell> list : board) {
			for (Cell c : list) {
				c.setEnabled(false);
				if (c.isBomb()) {
					c.setBackground(Color.red);
					c.setText("*");
				} else if (c.numAdjBombs() == 0)
					c.setText("");
				else c.setText("" + c.numAdjBombs());
			}
		}
	}

	public void onRightClick(Cell clickedCell) {
		if (clickedCell.getState() == Cell.CLICKED || clickedCell.getState() == Cell.EXPLODED)
			return;
		clickedCell.onFlag();
	}
}
