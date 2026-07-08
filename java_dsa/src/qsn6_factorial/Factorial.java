import java.util.*;
import java.math.*;
public class Factorial{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter n:");
        BigInteger n=sc.nextBigInteger();
        System.out.print(fact(n));
    }
    public static BigInteger fact(BigInteger n){
        if(n==0 || n==1)return 1;
        return n*fact(n-1);
    }
}