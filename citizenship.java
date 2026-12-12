import java.util.Scanner;

public class citizenship {
    public static void main(String[] arg){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter your age=");
        int age=sc.nextInt();
        System.out.print("enter your citizenship status in all caps=");
        String citizenship=sc.next();

        if(age>=18){
            if (citizenship.equals("INDIAN")){
                System.out.println("you are eligible for voting");}
            else{
                System.out.println("you are not eligible for voting");

            }}
    else{
              System.out.println("you are not eligible for voting");

            }
        }
    }
    

