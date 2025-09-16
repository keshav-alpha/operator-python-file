//import java.util.*;
public class bb {
    public static void main(String[] args){
       int[]num={1,56,74,3};
       int n=num.length;
       for(int i=0;i<n;i++){
        for(int j=i;j<n-i-1;j++){
              if(num[j]>num[j+1]){
                int temp=num[j];
                num[j]=num[j+1];
                num[j+1]=temp;
              }
        }
       }
    for(int k=0;k<n;k++){
        System.out.print(num[k]+",");
    }
}
}
