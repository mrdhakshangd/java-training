import java.util.Scanner;
public class ternary {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("enter num=");
        int num=sc.nextInt();
        String result=(num%2==0)?"even":"odd";
        System.out.print(result);
        }}