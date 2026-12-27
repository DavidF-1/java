import java.util.List;

public class MixedSum {

 /*
  * Assume input will be only of Integer o String type
  */
	public int sum(List<?> mixed) {	
    int res = 0;
    for(Object o: mixed){
      if( o instanceof String ){
        res += Integer.parseInt((String) o);
      } else {
        res += (Integer) o;
      }
    }
		return res;
	}
}
