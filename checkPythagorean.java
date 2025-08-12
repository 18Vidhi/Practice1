import java.util.*;
public class checkPythagorean {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextInt();
        double b = sc.nextInt();
        double c = sc.nextInt();
        if(a < c && b < c){
            double sum = Math.pow(a,2);
            double sum2 = Math.pow(b,2);
            double sum3 = Math.pow(c,2);
            if(sum + sum2 == sum3){
                System.out.println("Yes");
            }else{
                System.out.println("No");
            }
            
        }else{
            System.out.println("Wrong input");
        }

    }
    
}
