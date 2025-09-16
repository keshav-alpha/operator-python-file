public class linear {
    public static void main(String[] args) {
        int arr[] = {43,45,5,5,6,7,89,80};
        int key = 45;
        for(int i = 0;i<arr.length; i++){
            if(arr[i] == key){
                System.out.println(i);
                break;
            }
            else{
                System.out.println(" found");
            }
        }
    } 
}
