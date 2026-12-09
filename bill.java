
import java.util.Scanner;

public class bill {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

    System.out.println("enter unit=");
    int u=sc.nextInt();
    double bill;

    if(u<0){
        System.out.println("invalid");
    }
    else if(u<=100)
    { 
        bill= u*1.5;
        System.out.println("bill="+bill);
    }
    else if(u<=200)
    { 
        bill= u*2.5;
        System.out.println("bill="+bill);
    }
    else if(u<=300)
    { 
        bill= u*3.5;
        System.out.println("bill="+bill);
    }
else{
    bill=u*4.5;
    System.out.println("bill="+bill);
}
    }
}
