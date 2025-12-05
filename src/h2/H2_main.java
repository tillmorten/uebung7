package h2;
import java.util.Arrays;

public class H2_main {
public static void main(String[] args) {
   int[] a = {2,7,1,9};
   int[] b = {2,7,1,9};
    int start = 2;
    int end = 4;
   change(a, b, start, end);

   int[] ergebnis = change (a, b, start, end);
   System.out.println(Arrays.toString(ergebnis));
}

    public static int[] change(int[] a, int[] b, int start, int end){

        if(end<=start) {
            return new int[0];
        }
        //int [] c = Arrays.copyOfRange
      
       boolean identical = Arrays.compare(a,b)== 0 ;
        if(identical == false){
            return Arrays.copyOf(a,a.length);   
        }

        int[]sorted = Arrays.copyOf(a,a.length);
        Arrays.sort (sorted);

        return Arrays.copyOfRange(sorted, start, end);
           
        
        }

       
        
        }
       


