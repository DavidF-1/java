public class Clock
{
  public static int Past(int h, int m, int s) 
  {
    int ms = ( h*3600 +  m*60 +  s) *1000;
    return  ms;
  }
  
}
