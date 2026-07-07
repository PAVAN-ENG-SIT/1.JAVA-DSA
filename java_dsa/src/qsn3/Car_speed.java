import java.util.*;

public class Car_speed {
    public static void main(String[] args) throws Exception {
       Scanner sc=new Scanner(System.in);
        
    System.out.println("enter distance\n time\nspeed_limit: ");
       int dist=sc.nextInt();
       int time=sc.nextInt();
       int speed_limit=sc.nextInt();

        int speed=dist/time;
           System.out.println("speed:"+speed); 
       

       }
    }

