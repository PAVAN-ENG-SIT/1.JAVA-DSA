import java.util.*;

public class Authentication{
    public static void main(String[] args) throws Exception {
       Scanner sc=new Scanner(System.in);
        
    System.out.println("enter pin\n ");
    //    int n=sc.nextInt();
       int n=3;
       int og_pin=16112006;
       while(n>0){
        int pin=sc.nextInt();
            if(pin==og_pin){
                 System.out.println("Permission Granted");
                 break;
            }
            else if(n==0){
                System.out.println("access denied and locker locked");
            }
            else{
                System.out.println("wrong pin \n remainig chances left:" + (n-1));
            }

        n--;
            }
        }
    }

