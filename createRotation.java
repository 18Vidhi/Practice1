import java.util.Scanner;

public class createRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int n = sc.nextInt();
        int left = 0;
        int right = str.length();
        int i = 0;

        String res = str.substring(3, str.length());
        String res2 = str.substring(0,3 );
        System.out.println(res+res2);
    }
    
}
