package demineur;

import java.util.Scanner;

public class DémineurTxt{

     public static void main(String[] args) {
        int width = 10;
        int height = 10;
        int mines = 10;

        int toEncover = (width * height) - mines;

        Game g = new Game();
        g.setHeight(height);
        g.setWidth(width);
        g.setMines(mines);

        Grid grid = new Grid(g);

        try {
          boolean started = false;
          while (toEncover > 0){
            Scanner sc = new Scanner(System.in);

            System.out.println(String.format("%d/10 mines hidden",mines));
            System.out.println(grid);
            System.out.println("action? [o/f]");
            String action = sc.nextLine();
            switch (action) {
            case "o":
                {
                  System.out.println("horizontal index?");
                  int i = sc.nextInt();
                  System.out.println("vertical index?");
                  int j = sc.nextInt();
                  if (! started){
                    started = true;
                    grid.populate(grid.get(new Pair<Integer,Integer>(i,j)));
                  }
                  toEncover -= grid.get(new Pair<Integer,Integer>(i,j)).open();
                }
                break;
            case "f":
                {
                  System.out.println("horizontal index?");
                  int i = sc.nextInt();
                  System.out.println("vertical index?");
                  int j = sc.nextInt();
                  mines += grid.get(new Pair<Integer,Integer>(i,j)).toggleFlag();
                }
                break;
            default:
                { System.out.println("chelou action: ["+action+"]");}
                break;
            }
          }
          System.out.println(grid);
          System.out.println("gagné!");
        } catch (Explode e) {
          System.out.println(grid);
          System.out.println("perdu!");
        }
     }
}
