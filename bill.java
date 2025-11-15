import java.util.Scanner;

public class bill {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the uint");
        int unit=sc.nextInt();
        double bill=0;

        if(unit<=100){
            bill=unit*1.20;

        }else if(unit<=300){
            bill=1.20*100+(unit-100)*2;
        }else{
            bill=1.20*100+200*2+(unit-200)*3;
        }
         System.out.println("total bill : 300"+bill);


    }
    
}
