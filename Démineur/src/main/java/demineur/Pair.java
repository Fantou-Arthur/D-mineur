package demineur;

public class Pair<A,B>{
  private A left;
  private B right;

  public Pair(A a,B b){
    this.left = a;
    this.right = b;
  }

  public A fst(){ return this.left; }
  public B snd(){ return this.right; }

  @Override
  public String toString(){
    return String.format("(%s,%s)",this.left.toString(),this.right.toString());
  }

}
