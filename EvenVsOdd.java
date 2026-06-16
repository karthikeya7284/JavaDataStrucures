
public class EvenVsOdd{
    public static   int check(int num){
        if(num %2 ==0){
            return 1;
        }else{
            return 0;
        }
    }

    public static void main(String[] args) {
            int number = 8;
            System.out.println(number + " is " + check(number));
        
    }
    
}
