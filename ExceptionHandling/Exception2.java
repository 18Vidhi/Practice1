package ExceptionHandling;
class CustomException extends Exception{
    public CustomException(String message){
        super(message);
    }
}
public class Exception2 {
    public static void main(String[] args) throws CustomException {
        int x = 10;
        int y = 0;

        if(y > x){
            throw new CustomException("Exception : y can not be greater than x");
        }
        else if(y == 0){
            throw new CustomException("Y can not be 0");
        }

        int result = x/y;
        System.out.println("Result : "+ result);
    }
    
}
