import java.util.*;
public class two_darray {
    public static void main(String[] args) {
        int arr[][]=new int[3][3];
        System.out.println("enter 9 elements/numbers");
        Scanner sc=new Scanner(System.in);
        int n=3; int m=3;
        // adding the elements 
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        // getting the elemenets
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
