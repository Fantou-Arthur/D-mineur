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
        long Chrono = 0;

        try {
          boolean started = false;
          while (toEncover > 0){
            Scanner sc = new Scanner(System.in);

            System.out.println(String.format("%d/%d mines hidden", countResteMines,mines));
            System.out.println(grid);
            System.out.println("action? [o/f]");
            String action = sc.nextLine();
            switch (action) {
            case "o":
                {
                  System.out.println("Saisissez la colonne");
                  int i = sc.nextInt();
                  i = i-1;
                  System.out.println("Saisissez la ligne");
                  int j = sc.nextInt();
                  j = j-1;
                  if (! started){
                      Chrono = System.currentTimeMillis();
                      started = true;
                      grid.populate(grid.get(new Pair<Integer,Integer>(i,j)));
                  }
                  System.out.println("openning a cell");
                  toEncover -= grid.get(new Pair<Integer,Integer>(i,j)).open();
                }
                break;
            case "f":
                {
                  System.out.println("horizontal index?");
                  int i = sc.nextInt();
                  System.out.println("vertical index?");
                  int j = sc.nextInt();
                  countResteMines += grid.get(new Pair<Integer,Integer>(i,j)).toggleFlag();
                }
                break;
            default:
                { System.out.println("chelou action: ["+action+"]");}
                break;
            }
            System.out.println("reste a cocher :" + toEncover);
            System.out.println("reste mines :" + countResteMines);
          }
          System.out.println(grid);
          long Heure_de_fin = System.currentTimeMillis();
          long temps = (Heure_de_fin - Chrono) / 1000;
          System.out.println("gagné en " + temps + " secondes !");
          Scanner sc = new Scanner(System.in);
          System.out.println("Rentrez votre Pseudo");
          String pseudo = sc.nextLine();
          System.out.println("Pseudo: " + pseudo);
          ScoreManager.saveScore(width, height, mines, pseudo, temps);
        } catch (Explode e) {
          System.out.println(grid);
          System.out.println("perdu!");
        }
     }
}
