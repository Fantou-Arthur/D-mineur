package demineur;

import java.util.HashSet;
import java.util.Set;

public class Utils{

  /// Méthode qui transforme des coordonnées en un nombre (code)
  public static int encodePair(int n, int m, Pair<Integer,Integer> p){
    return (n*(p.snd())+p.fst());
  }

  /// Méthode qui transforme le code en coordonnées
  public static Pair<Integer,Integer> decodePair(int n, int m, int k){
    int i = k % n;
    int j = k / n;
    return new Pair<Integer,Integer>(i,j);
  }

  /// Méthode qui détecte les voisins d'une cellule
  public static Set<Pair<Integer,Integer>> neighbourhood(int n,int m, Pair<Integer,Integer> p){
    Set<Pair<Integer,Integer>> neigh = new HashSet<Pair<Integer,Integer>>();
    // On crée un carré 3*3 autour de la case en regardant à gauche et à droite de la case
    for (int i = Math.max(0,p.fst()-1);i<Math.min(p.fst()+2,n);i++){ //Pour les coordonnées horizontales
      for (int j = Math.max(0,p.snd()-1);j<Math.min(p.snd()+2,m);j++){ //Pour les coordonnées verticales
        if (i != p.fst() || j != p.snd()){ neigh.add(new Pair<Integer,Integer>(i,j)); } //On ajoute les cases calculées sauf la case courante
      }
    }
    //System.out.println("neighbours : " + neigh);
    return neigh;
  }
}
