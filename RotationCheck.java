public class RotationCheck {
    public static void main(String[] args) {
        String str1 = "coding";
        String str2 = "incodg";
        
        String str3 = str1 + str1;

        if(str3.contains(str2)){
            System.out.println("Rotation Found");

        }
        else{
            System.out.println("Rotation not found");
        }

    
    }
    
}
