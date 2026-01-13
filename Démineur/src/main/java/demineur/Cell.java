package demineur;

import java.util.ArrayList;


public class Cell{

    private Pair<Integer, Integer> coordinate;

    public Cell(Pair<Integer, Integer> point){
        this.coordinate = point;
    }

    public void setMine(){
    }

    public Pair<Integer, Integer> getCoordinate(){
        return this.coordinate;
    }

    public ArrayList<Cell> getNeighbors() {
        return null;
    }


    public void linkNeighbour(Cell c){
    }


    public int neighbouringMines(){
        return 0;
    }
    
    public int open() throws Explode{
        return 0;
    }

    public int toggleFlag(){
        return 0;
    }
    
    public boolean isOpen(){
        return false;
    }

    public boolean isFlagged(){
        return false;
    }

    public boolean isMined(){
        return false;
    }

    public void discover(){
    }

    @Override
    public String toString(){
        return "";
    }
}
