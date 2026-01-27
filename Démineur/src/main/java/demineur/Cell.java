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

    /// Méthode qui affiche le nombre de mines voisines à une cellule
    public int neighbouringMines(){
        int rep = 0; //Initialisation de ce nombre
        //System.out.println(this.listNeighbors);
        for (Cell c : this.listNeighbors) { //Parmi les cellules voisines
            //System.out.println(this.coordinate + " : " + Integer.toString(c.isMined()? 1 : 0));
            rep += c.isMined()? 1 : 0; //Si elles sont minées, on ajoute 1 à chaque fois sinon le nombre est tel quel
        }
        return rep; //On retourne le nombre de mines voisines
    }

    ///Méthode qui change le comportement de la partie en fonction de la nature de la cellule ouverte et compte le nombre de cellules ouvertes
    public int open() throws Explode {
        if (this.isOpen) {
            return 0;
        }
        this.isOpen = true;//On modifie l'état de l'ouverture de la cellule à vrai...
        int nb = 1;//... donc le nombre de cellules ouvertes est 1
        if (this.isMine) {//Si la cellule est une mine
            throw new Explode();//On instancie l'exception Explode, qui va arrêter la partie
        }

        if (this.neighbouringMines() == 0) {
            for (Cell ca : this.listNeighbors) {//On parcourt chaque cellule parmi toutes les cellules voisines
                if (!ca.isMined() && !ca.isOpen() && !ca.isFlagged()) {//Si la cellule n'est pas minée, pas découverte et non marquée par un drapeau
                    nb += ca.open();//On incrémente le nombre de cellules ouvertes
                }
            }
        }

        return nb;//On retourne le nombre de cellules ouvertes
    }

    /// Méthode qui permet de mettre un drapeau sur une cellule
    public int toggleFlag(){
        this.isFlagged = !this.isFlagged; //On considère que la cellule a un drapeau
        if(this.isFlagged){ //Si la cellule a un drapeau
            return -1; //On enlève 1 au nombre de drapeaux qu'on peut encore mettre
        }
        return 1; //Sinon, le nombre de drapeaux restants reste inchangé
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

    /// Afficher le comportement des cellules dans la grille
    @Override
    public String toString(){
        if(isOpen){ //A l'ouverture d'une cellule
            if(isMine){ //Si elle est minée
                return "x"; //On la marque d'une croix
            }
            return ""+Integer.toString(this.neighbouringMines()); //Sinon, on la marque avec le nombre de mines voisines
        }
        if(isFlagged){ //Si elle est marquée d'un drapeau
            return "f"; //On la marque avec f
        }
        return ""; //La cellule est vide par défaut
    }
}
