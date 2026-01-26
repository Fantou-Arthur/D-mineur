package demineur;

import java.util.Set;
import java.util.HashSet;
import java.util.Random;

public class Grid{

  private Cell[][] grid;
  private Game game;

  public Grid(Game g){
    //System.out.println("initialization Grid");
    int n = g.getWidth();
    int m = g.getHeight();
    //System.out.println("n :" + n);
    //System.out.println("m :" + m);

    this.grid = new Cell[n][m];
    this.game = g;

    for(int i = 0; i < n; i++){
      for(int j = 0; j < m; j++){
        this.grid[i][j] = new Cell(new Pair<Integer,Integer>(i,j));
      }
    }

    for(int i = 0; i < n; i++){
      for(int j = 0; j < m; j++){
        for (Pair<Integer,Integer> p : Utils.neighbourhood(n,m,new Pair<Integer,Integer>(i,j))){
          this.grid[i][j].linkNeighbour(this.grid[p.fst()][p.snd()]);
        }
      }
    }

  }

  public Pair<Integer, Integer> getDimensions(){
    return new Pair<Integer, Integer> (this.game.getWidth(), this.game.getHeight());
  }

  public Cell get(Pair<Integer, Integer> p){
    if (p.fst() < this.game.getWidth() && p.snd() < this.game.getHeight()){
      return this.grid[p.fst()][p.snd()];
    } else { return null; }
  }

  public void populate(Cell c){
    int n = this.game.getWidth();
    int m = this.game.getHeight();
    int k = this.game.getMines();

    Random random = new Random();
    int code;
    Pair<Integer,Integer> point;
    Set<Integer> mines = new HashSet<Integer>();

    mines.add(Utils.encodePair(n,m,c.getCoordinate()));
    for (Cell d : c.getNeighbors()){
      mines.add(Utils.encodePair(n,m,d.getCoordinate()));  
    }

    for (int i = 0; i< k; i++){
      do{
        code = random.nextInt(n*m);
      } while (mines.contains(code));
      mines.add(code);
    }

    mines.remove(Utils.encodePair(n,m,c.getCoordinate()));
    for (Cell d : c.getNeighbors()){
      mines.remove(Utils.encodePair(n,m,d.getCoordinate()));
    }

    for (int p : mines ){
      point = Utils.decodePair(n,m,p);
      this.grid[point.fst()][point.snd()].setMine();
    }
    /*
    for(Cell[] line : this.grid){
      for(Cell ca : line){
        for(Pair<Integer, Integer> nei : Utils.neighbourhood(n, m, ca.getCoordinate())) {
          ca.linkNeighbour(this.get(nei));
        }
        System.out.print(ca.getCoordinate() + " : ");
        for(Cell cb :  ca.getNeighbors()){
          System.out.print(cb.getCoordinate());
        }
        System.out.println();
      }
    }
    */
    System.out.println("end populating !");
  }

  @Override
  public String toString(){
    String res = "";
    for (int j = this.game.getHeight() - 1; 0 <= j; j--){
      for (int i = 0; i < this.game.getWidth(); i++){
        res += "["+this.grid[i][j]+"]";
      }
      res += "\n";
    }
    return res;
  }
}
