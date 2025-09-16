import java.util.Scanner;

public class array {

public static void main(String[] args) {
    //int[] arr = (22,45,34,56,35); 
   Scanner sc = new Scanner(System.in);
   int[] arr = new int[5];

    System.out.println("enter the element in an array");
   for(int i = 0 ; i< arr.length; i++){
    arr[i] = sc.nextInt();


   }
   int max = 0;
   for(int i = 0 ; i< arr.length;i++){
        if(arr[i] > max){
            max = arr[i];

        }
        // System.out.println( " the greatest no is" +max);
   }
   



    }
}
