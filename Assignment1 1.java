import java.io.*;
import java.util.Scanner;

class RotateArray {
    public static int[] rotate(int[] arr, int d) {
        int n = arr.length;
        int tmp[] = new int[n];
        
        for(int i=d, j=0; i<n; i++, j++) {
            tmp[j] = arr[i];
        }
        
        for(int i=0, j=n-d; i<d; i++, j++) {
            tmp[j] = arr[i];
        }
        
        return tmp;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = sc.nextInt();
        
        int arr[] = new int[n];
        for(int i=0; i<n; i++) {   
            arr[i]=sc.nextInt();  
        }  
        
        int result[] = rotate(arr, d);
        
        for(int i=0; i<n; i++) {
            System.out.printf(result[i] + " ");
        }

        sc.close();
    }
}