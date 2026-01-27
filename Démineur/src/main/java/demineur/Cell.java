package demineur;

import java.util.Set;
import java.util.List;
import demineur.Utils;
import java.util.ArrayList;


public class Cell{

    private Pair<Integer, Integer> coordinate;

    private boolean isMine = false;
    private boolean isOpen = false;
    private boolean isFlagged = false;

    private ArrayList<Cell> listNeighbors = new ArrayList<Cell>();

    public Cell(Pair<Integer, Integer> point){
        this.coordinate = point;
    }

    public void setMine(){
        this.isMine = true;
    }

    public Pair<Integer, Integer> getCoordinate(){
        return this.coordinate;
    }

    public ArrayList<Cell> getNeighbors() {
        return this.listNeighbors;
    }



    public void linkNeighbour(Cell c){
        this.listNeighbors.add(c);
    }


    public int neighbouringMines(){
        int rep = 0;
        //System.out.println(this.listNeighbors);
        for (Cell c : this.listNeighbors) {
            //System.out.println(this.coordinate + " : " + Integer.toString(c.isMined()? 1 : 0));
            rep += c.isMined()? 1 : 0;
        }
        return rep;
    }

    public int open() throws Explode {
        if (this.isOpen) {
            return 0;
        }
        this.isOpen = true;
        int nb = 1;
        if (this.isMine) {
            throw new Explode();
        }

        if (this.neighbouringMines() == 0) {
            for (Cell ca : this.listNeighbors) {
                if (!ca.isMined() && !ca.isOpen() && !ca.isFlagged()) {
                    nb += ca.open();
                }
            }
        }

        return nb;
    }

    public int toggleFlag(){
        this.isFlagged = !this.isFlagged;
        if(this.isFlagged){
            return -1;
        }
        return 1;
    }
    
    public boolean isOpen(){
        return this.isOpen;
    }

    public boolean isFlagged(){
        return this.isFlagged;
    }

    public boolean isMined(){
        return this.isMine;
    }

    public void discover(){
        if(!this.isFlagged && !this.isOpen){
            this.isOpen = true;
        }
    }

    @Override
    public String toString(){
        if(isOpen){
            if(isMine){
                return "x";
            }
            return ""+Integer.toString(this.neighbouringMines());
        }
        if(isFlagged){
            return "f";
        }
        return "";
    }
}
