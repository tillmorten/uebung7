package h1;

public class H1_main {
    public static void main(String[] args) {
        Zahl number = new Zahl();
        number.num = 103;
        number.setEven();
        number.setSmall();
        number.setPositive();
    System.out.println(number.even+" "+number.small+" "+number.positive);
}
}
