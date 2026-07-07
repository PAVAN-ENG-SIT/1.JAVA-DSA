import java.util.*;
public class Leap_year{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    System.out.println("enter year:\n");        
        int year=sc.nextInt();
        leap(year);
        
    }
    public static void leap(int year){
        if(year%400 ==0 || (year%4==0 && year%100 != 0)){
            System.out.println("yes it is a leap year");
        }else{
        System.out.println("No it is not a leap year");

        }
    }
}