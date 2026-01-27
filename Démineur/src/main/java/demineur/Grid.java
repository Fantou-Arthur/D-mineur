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

    //Ajouter des cellules dans la grille
    for(int i = 0; i < n; i++){
      for(int j = 0; j < m; j++){
        this.grid[i][j] = new Cell(new Pair<Integer,Integer>(i,j));
      }
    }

    //Associer des cellules à des voisins dans la grille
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

  //Récupérer les coordonnées des cellules
  public Cell get(Pair<Integer, Integer> p){
    if (p.fst() < this.game.getWidth() && p.snd() < this.game.getHeight()){ //Si les cordonnées des cellules sont dans les limites de la grille
      return this.grid[p.fst()][p.snd()]; //On les récupère
    } else { return null; } //Sinon on renvoie null
  }

  //Remplir la grille
  public void populate(Cell c){
    int n = this.game.getWidth();
    int m = this.game.getHeight();
    int k = this.game.getMines();

    Random random = new Random();
    int code;// Représente une case de la grille
    Pair<Integer,Integer> point;
    Set<Integer> mines = new HashSet<Integer>(); //Stocker les cordonnées des cellules considérées comme des mines par défaut

    mines.add(Utils.encodePair(n,m,c.getCoordinate())); //On récupère les coordonnées et on les met sous forme d'un nombre
    for (Cell d : c.getNeighbors()){ //Pour chaque cellule voisine
      mines.add(Utils.encodePair(n,m,d.getCoordinate())); //On les ajoute à l'ensemble des mines
    }

    //Placer au hasard k "mines" dans la grille
    for (int i = 0; i< k; i++){
      do{
        code = random.nextInt(n*m);//On prend un numéro de case au hasard
      } while (mines.contains(code)); //Tant qu'on n'a pas un numéro pas encore tiré, on recommence
      mines.add(code); //On ajoute le numéro pas encore tiré dans la liste
    }

    //Retirer les "mines" de la liste
    mines.remove(Utils.encodePair(n,m,c.getCoordinate()));
    for (Cell d : c.getNeighbors()){
      mines.remove(Utils.encodePair(n,m,d.getCoordinate()));
    }

    // On place les vraies mines dans la grille
    for (int p : mines ){ // Pour chaque numéro défini dans mines
      point = Utils.decodePair(n,m,p); //On donne son équivalent en coordonnées
      this.grid[point.fst()][point.snd()].setMine(); //A ces cordonnées sont associées une mine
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

  //Afficher la grille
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
