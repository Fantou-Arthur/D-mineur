package demineur;

import java.io.File;
import java.util.Scanner;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.io.FileInputStream;

public class DémineurTxt{

     public static void main(String[] args) throws IOException {
        String settingsPath = "gameSettings.properties";
        Properties gameSettings = new Properties();
        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        InputStream is = classloader.getResourceAsStream(settingsPath);
        gameSettings.load(is);

        int width = Integer.decode(gameSettings.getProperty("width"));
        int height = Integer.decode(gameSettings.getProperty("height"));
        int mines = Integer.decode(gameSettings.getProperty("mines"));

        int countResteMines = mines;

        int toEncover = (width * height) - mines;

        Game g = new Game();
        g.setHeight(height);
        g.setWidth(width);
        g.setMines(mines);

        Grid grid = new Grid(g);

        /// Déroulé d'une partie de démineur
        try {
          boolean started = false;
          while (toEncover > 0){ //Tant qu'on a pas découvert toutes les cellules, il se passe ceci
            Scanner sc = new Scanner(System.in); //Pour interagir avec le programme dans la console

            System.out.println(String.format("%d/%d mines hidden", countResteMines,mines)); //On affiche le nombre de mines cachées, le nombre de mines restantes
            System.out.println(grid); //On affiche la grille
            System.out.println("action? [o/f]"); //On demande à l'utilisateur s'il veut ouvrir une cellule ou la marquer d'un drapeau
            String action = sc.nextLine(); //Après chaque action, on affiche la ligne suivante
            switch (action) { //Pour une action donnée
            case "o": //Si on ouvre une cellule
                {
                  System.out.println("horizontal index?"); //On demande l'indice de la ligne i
                  int i = sc.nextInt(); //L'utilisateur renseigne l'indice et valide
                  System.out.println("vertical index?"); //Pareil pour l'indice de la colonne j
                  int j = sc.nextInt();
                  if (! started){ //Quand on fait son choix
                    started = true; //La partie est lancée
                    grid.populate(grid.get(new Pair<Integer,Integer>(i,j))); //On remplit la grille
                  }
                  System.out.println("openning a cell");
                  toEncover -= grid.get(new Pair<Integer,Integer>(i,j)).open(); //Le nombre de cellules à découvrir diminue
                }
                break;
            case "f": //Si on marque une cellule d'un drapeau
                {
                  System.out.println("horizontal index?");
                  int i = sc.nextInt();
                  System.out.println("vertical index?");
                  int j = sc.nextInt();
                  countResteMines += grid.get(new Pair<Integer,Integer>(i,j)).toggleFlag(); //Le nombre de mines à découvrir diminue
                }
                break;
            default:
                { System.out.println("chelou action: ["+action+"]");}
                break;
            }
            System.out.println("reste a cocher :" + toEncover); //On affiche le nombre de cellules restantes
            System.out.println("reste mines :" + countResteMines); //Pareil pour le nombre de mines
          }
          System.out.println(grid); //Quand toutes les cellules ont été découvertes sans tomber sur une ligne
          System.out.println("gagné!"); //On a gagné
        } catch (Explode e) { //Si on est tombé sur une mine, la partie s'arrête et on a perdu
          System.out.println(grid);
          System.out.println("perdu!");
        }
     }
}
