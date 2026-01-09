package h2;

public class Spielstein {

	
	private int currentRow;
	private int currentCol;
	private Spielbrett brett;

	// getters und setters:
	
	public int getCurrentRow() {
		return currentRow;
	}

	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}

	public int getCurrentCol() {
		return currentCol;
	}

	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}

	public Spielbrett getBrett() {
		return brett;
	}

	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}

	// Konstruktor:

	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.currentRow = indexRow;
		this.currentCol = indexCol;
		this.brett = brett;
	}

	// Methode movesOut:

	private boolean movesOut() {
		Feld f = brett.getBrett()[currentRow][currentCol];
		char d = f.getDirection();
		int dim = brett.getDim();
		if (currentRow == 0 && d == 'U' || currentRow == dim - 1 && d == 'D' || currentCol == 0 && d == 'L'
				|| currentCol == dim - 1 && d == 'R') {
			return true;
		} else {
			return false;
		}
	}

	public void go(int n) {
		for (int i = 0; i < n; i++) {
			Feld f = brett.getBrett()[currentRow][currentCol];
			if (f.isBoese()) {
				return;
			}
			if (movesOut()) {
				return;
			}

			char d = f.getDirection();

			if (d == 'U') {
				currentRow--;
			}
			if (d == 'D') {
				currentRow++;
			}
			if (d == 'L') {
				currentCol--;
			}
			if (d == 'R') {
				currentCol++;
			}
		}
	
	}
}
