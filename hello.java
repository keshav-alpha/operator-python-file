import java.util.Scanner;
class hello{
    static String number(int num){
        if (num %2== 0)
        {
            return "Even";
        }
        else
            return "odd" ;
    }
    
    public static void main(String[] args) {
        System.out.println(number(5));;
    }
    }
