package ExceptionHandling;

class CustomException extends Exception{
    public CustomException(String message){
        super(message);
    }
}
public class Exception1 {
    public static void main(String[] args) throws CustomException {
        int x = 10;
        int y = 20;

        if(y>x){
            throw new CustomException("Invalid values: y should be less than x");
        }
        int result =  x / y;
        System.out.println(result);
    }
    
}

