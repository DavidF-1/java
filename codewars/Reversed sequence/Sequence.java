public class Sequence{

  public static int[] reverse(int n){
    int[] r = new int[n];
    int loop = 0;
    while(n>0){
      r[loop] = n;
      n-=1;
      loop+=1;
    }
    return r;
  }

}
