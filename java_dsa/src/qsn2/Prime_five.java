import java.util.*;
public class Prime_five {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n=5;
        boolean res=true;
        if(n<=1){
            System.out.print("no not a prime");
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                res=false;
                break;
            }
        }
        if(res){
            System.out.print("no not a prime");
        }
        else{
            System.out.print("yes it is a prime");
        }

}
}