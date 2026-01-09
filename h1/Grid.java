package h1;

public class Grid {
	
	//Objektattribut DEKLARIEREN:
	private Cell[][] gridArray;

	//getter & setter:
	public Cell[][] getGridArray() {
		return gridArray;
	}
    public void setGridArray(Cell[][] gridArray) {
		this.gridArray = gridArray;
	}
    
    //Konstruktor:
	public Grid(Cell[] cells, int gridRows, int gridCols) {
		
	gridArray = new Cell[gridRows][gridCols]; //gridRows Zeilen und gridCols Spalten
	
	// alle Zellen erzeugen:
	
	for(int r=0; r<gridRows; r++) {
		for(int c=0; c<gridCols; c++) {
			gridArray[r][c] = new Cell(r,c,false);
		}
	}
	// übereinstimmende Zellen lebendig setzen:
	
	for(Cell cell : cells) {
		int r = cell.getIndexRow();
		int c = cell.getIndexCol();
		
		if(r >= 0 && r<gridRows && c>=0 && c<gridCols) {
			gridArray[r][c].setAlive(true);
		}
	}
	//Startgeneration:
	for(int r=0; r<gridRows; r++) {
		for(int c=0; c< gridCols; c++) {
			gridArray[r][c].countLivingNeighbors(gridArray);
		}
	}
	}
	public void computeNextGen() {
		//Nachbarn zählen:
		for(int r=0; r<gridArray.length;r++) {
			for(int c=0; c<gridArray[0].length;c++) {
				gridArray[r][c].countLivingNeighbors(gridArray);
			}
		}
		for(int r=0;r<gridArray.length; r++) {
			for(int c=0; c<gridArray[0].length;c++) {
				gridArray[r][c].setAlive(gridArray[r][c].getIsAliveNextGen());
				
			}
		}
		
	}
	public void computeGeneration(int n) {
		if(n==0) return;
		for(int i=0; i<n; i++) {
			computeNextGen();
		}
	}
}


