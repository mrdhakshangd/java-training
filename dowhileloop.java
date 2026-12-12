
import java.util.Scanner;

public class dowhileloop {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int choice;
        do { 
           System.out.println("peru thuuku thorai");
           System.out.println("uuru theni mavattam");
           System.out.println("injaaraa");
           System.out.println("onne ila rendaa");
           choice=sc.nextInt();
        } while (choice!=0);
        System.out.println("vaalgaa vazhamudan");
        sc.close();
    }
}
