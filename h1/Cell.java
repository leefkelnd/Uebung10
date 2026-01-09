package h1;

public class Cell {
	
	// Attribute
	private int indexRow;
	private int indexCol;
	private boolean alive;
	private int numLivingNeighbors;
	private boolean isAliveNextGen;
	
	// Getter und Setter:
	public int getIndexRow() { return indexRow;}
	public void setIndexRow(int indexRow) {this.indexRow = indexRow;}
	
	public int getIndexCol() {return indexCol;}
	public void setIndexCol(int indexCol) {this.indexCol = indexCol;}
	
	public boolean getAlive() {return alive;}
	public void setAlive(boolean alive) {this.alive = alive;}
	
	public int getNumLivingNeighbors() { return numLivingNeighbors;}
	public void setNumLivingNeighbors(int numLivingNeighbors) {this.numLivingNeighbors=numLivingNeighbors;}
	
	public boolean getIsAliveNextGen() {return isAliveNextGen;}
	public void setIsAliveNextGen(boolean isAliveNextGen) {this.isAliveNextGen = isAliveNextGen;}
	
	
	// KOnstruktoren:
	public Cell(int indexRow, int indexCol, boolean alive) {
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;
		this.numLivingNeighbors = 0;
		this.isAliveNextGen = false;	
	}
	public Cell(int indexRow, int indexCol) {
		this(indexRow, indexCol, false);
	}
	
	//Methoden:
	public void countLivingNeighbors(Cell[][] gridArray) {
		int count = 0;
		for (int r=indexRow-1; r<= indexRow +1;r++) {
			for(int c=indexCol -1; c<= indexCol +1; c++) {
				
				if(r<0 || r>= gridArray.length || c<0 || c>= gridArray[0].length)
					continue;
				
				if(r==indexRow && c==indexCol)
					continue;
				
				if (gridArray[r][c].getAlive()) {
					count++;
				}
			}
		} this.numLivingNeighbors = count;
		decideNextStatus();
	}
	private void decideNextStatus() {
		if(alive==true) {
			if( numLivingNeighbors==2 || numLivingNeighbors==3 ){
			isAliveNextGen = true;
		} else if(numLivingNeighbors==3) {
			isAliveNextGen = true;
		}else isAliveNextGen = false;
	}
	
	}}

