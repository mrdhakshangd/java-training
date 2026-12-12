import java.util.Scanner;
public class mark {
    public static void main(String[]arg){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter ur marks=");
        int m=sc.nextInt();

        if(m>90){
            System.out.println("garde=o");
        }
        else if(m>80){
            System.out.println("garde=a");
        }
        else if(m>70){
            System.out.println("garde=b");
        }
        else if(m>60){
            System.out.println("garde=c");
        }
        else if(m>50){
            System.out.println("garde=d");
        }
    else {
            System.out.println("garde=ra");
        }
        
    }
}
