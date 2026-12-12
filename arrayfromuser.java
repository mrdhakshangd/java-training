import java.util.Scanner;
public class arrayfromuser {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     System.out.print("enter size of array =");
     int n=sc.nextInt();
     int[]arr=new int[n];
     System.out.println("enter "+ n+" numbers");
     for (int i=0;i<n;i++){
        arr[i]=sc.nextInt();
     }
     System.out.println("arry elements are:");
     for (int i=0;i<n;i++){
        System.out.println(arr[i]);
     }sc.close();
    }
}
