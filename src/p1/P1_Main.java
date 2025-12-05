package p1;

public class P1_Main {
    public static void main(String[] args)  {
         multFrac(5,2,3,4);

         bruch a = new bruch (5,2);
         bruch b = new bruch (3,4);
         multFrac(a,b);
    }
    public static void multFrac(int z1, int n1, int z2, int n2){ 
    
       int zaehler = z1 * z2;
       int nenner = n1 * n2;

       System.out.println(zaehler + ":" + nenner);
        
    }

    public static void multFrac(bruch a, bruch b){
        multFrac(a.z,a.n,b.z,b.n);


// System.out.println("multFrac(5,2,3,4) = " + zaehlerErg + ":" + nennerErg);
}
}

