package model;

import java.util.ArrayList;

import javax.swing.JButton;

public class Cell extends JButton {

	private static final long serialVersionUID = 1L;
	
	private int state;
	public static final int UNCLICKED = 0;
	public static final int FLAGGED = 1;
	public static final int CLICKED = 2;
	public static final int EXPLODED = 4;
	protected boolean isBomb;
	private boolean isFlagged;
	private int posX;
	private int posY;
	protected ArrayList<Cell> adjCells;
	
	public Cell(int x, int y) {
		isBomb = false;
		setState(UNCLICKED);
		this.posX = x;
		this.posY = y;
		isFlagged = false;
		adjCells = new ArrayList<>();
		setVisible(true);
	}
	
	/**
	 * @return the state
	 */
	public int getState() {
		return state;
	}

	/**
	 * @param state the state to set
	 */
	private void setState(int state) {
		this.state = state;
	}
	
	public int getX() {
		return posX;
	}
	
	public int getY() {
		return posY;
	}
	
	public boolean isBomb() {
		return isBomb;
	}

	protected void onClick(boolean isFirstClick) {

		switch(this.getState()) {
		case FLAGGED:
			return;	
		case UNCLICKED:
			if (isFirstClick && isBomb) {
				isBomb = false;
				setState(CLICKED);
			}
			if (isBomb) { //what do do if a bomb is uncovered
				setText("*");
				setState(EXPLODED);
				setEnabled(false);
				return;
			} else { //what to do if the uncovered cell is not a bomb
				setEnabled(false);
				setState(CLICKED);
			}
			if (numAdjBombs() == 0) { //recursive zero out function
				for (Cell c : adjCells) {
					if (c.getState() == UNCLICKED) {
						c.onClick(false);
					}
				}
			} else setText("" + numAdjBombs());
			break;
		case CLICKED:
			if (countAdjFlags() == numAdjBombs()) {
				for (Cell c : adjCells) {
					if (c.getState() == UNCLICKED) {
						c.onClick(false);
						if (c.getState() == EXPLODED)
							this.setState(EXPLODED); 
		//this cell is not actually exploded, but the game manager would not know the adjacent cell exploded otherwise
					}
				}
			}
			break;
		case EXPLODED:
			return;
		default:
			throw new IllegalArgumentException("Invalid state.");
		}
	}

	private int countAdjFlags() {
		int flags = 0;
		for (Cell c : adjCells) {
			if (c.getState() == FLAGGED)
				flags++;
		}
		return flags;
	}
		 
		

	public int numAdjBombs() {
		int bombCount = 0;
		for (Cell c : adjCells) {
			if (c.isBomb) bombCount++;
		}
		return bombCount;
	}
	
	public void onFlag() {
		isFlagged = !isFlagged;
		if (isFlagged) {
			setState(FLAGGED);
			setText("F");
		}
		else {
			setState(UNCLICKED);
			setText("");
		}
	}
	
	public void setAdjCells(Cell c) {
		if (this.isAdjacentTo(c)) {
			adjCells.add(c);
		}
	}
	
	private boolean isAdjacentTo(Cell c) {
		int diffX = Math.abs(c.getX() - this.getX());
		int diffY = Math.abs(c.getY() - this.getY());
		if ((diffX <= 1 && diffY <= 1) && (this != c))
			return true;
		else return false;
	}
	
}
