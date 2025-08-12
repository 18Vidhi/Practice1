import java.util.*;
public class MergeAlternatingString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        String b = sc.next();
        StringBuilder c = new StringBuilder();
        int minLength = Math.min(a.length() , b.length());

        for(int i = 0; i<= minLength - 1; i++){
            c.append(a.charAt(i)).append(b.charAt(i));
        }
        if(a.length() > b.length()){
            c.append(a.substring(minLength));
        }
        else{
            c.append(b.substring(minLength));
        }
        System.out.println(c);

        // a= abc, b= xyz123
        // c= axbycz123
    }
    
}
