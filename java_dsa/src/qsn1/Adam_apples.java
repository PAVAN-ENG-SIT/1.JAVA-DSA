import java.util.*;

public class Adam_apples {
    public static void main(String[] args) throws Exception {
       Scanner sc=new Scanner(System.in);
        
System.out.println("enter total apples\nnumber of app given to each person \nnumber of people: ");
       int total=sc.nextInt();
       int nap=sc.nextInt();
       int n=sc.nextInt();

        int given=n*nap;
        int rem=total-(nap*n);  
       if(rem>0){
        System.out.println("the apples given by adam are:"+given);
        System.out.println("the remaining apples with adam are:"+rem);
       }
       else{
           System.out.println("the remaining apples with adam are zero"); 
       }

       }
    }

