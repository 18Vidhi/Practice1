import java.util.*;
public class BalanacedString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int counta = 0;
        int countb = 0;
        for(int i = 0; i< str.length(); i++){
            if(str.charAt(i) == 'A' || str.charAt(i) == 'a'){
                counta = counta + 1;
            }
            else if(str.charAt(i) == 'B' || str.charAt(i) == 'b'){
                countb = countb + 1;
            }
        }
        if(counta == countb){
            System.out.println("Yes");
        }else{
            System.out.println("NO");
        }
    }

    //for(char ch : s.toCharArray())      
    //if(ch == 'a' || ch == 'B')
    
}
