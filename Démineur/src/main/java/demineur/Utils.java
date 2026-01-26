package demineur;

import java.util.HashSet;
import java.util.Set;

public class Utils{

  public static int encodePair(int n, int m, Pair<Integer,Integer> p){
    return (n*(p.snd())+p.fst());
  }

  public static Pair<Integer,Integer> decodePair(int n, int m, int k){
    int i = k % n;
    int j = k / n;
    return new Pair<Integer,Integer>(i,j);
  }

  public static Set<Pair<Integer,Integer>> neighbourhood(int n,int m, Pair<Integer,Integer> p){
    Set<Pair<Integer,Integer>> neigh = new HashSet<Pair<Integer,Integer>>();
    for (int i = Math.max(0,p.fst()-1);i<Math.min(p.fst()+2,n);i++){
      for (int j = Math.max(0,p.snd()-1);j<Math.min(p.snd()+2,m);j++){
        if (i != p.fst() || j != p.snd()){ neigh.add(new Pair<Integer,Integer>(i,j)); }
      }
    }
    //System.out.println("neighbours : " + neigh);
    return neigh;
  }
}
