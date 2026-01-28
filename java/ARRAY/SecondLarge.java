// import java.util.Arrays;
// import java.util.Scanner;

class Second{
    void Element(int arr[]){
        int max=Integer.MIN_VALUE;
        for(int i =0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        // int max=findMax(arr);
        // for(int i=0;i<arr.length;i++){
        //     if(arr[i]==max){
        //         max=Integer.MIN_VALUE;
        //     }
        // }
        // int senconele=findMax(arr);
<<<<<<< HEAD
        System.out.println(max);
=======
>>>>>>> 263b0ec51517f48cc5c1498a8bc156f42e5b1847
    }
}
public class SecondLarge {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        // int n=arr.length;
        Second sc=new Second();
        sc.Element(arr);
    }
}
