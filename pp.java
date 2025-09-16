import java.util.*;
public class pp {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int r=1;
    for (int i=1;i<=n;i++){
       r=r*i;
    }
    System.out.println("Factorial is :"+ r);
}
}
