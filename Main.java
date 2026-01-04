package OOps.Calculator;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        BigInteger num1,num2,num3;
        System.out.println("Enter the num1:");
        num1=new BigInteger(sc.nextLine());
        int n1= num1.intValue();
        System.out.println("Enter the num1:");
         num2=new BigInteger(sc.nextLine());
        int n2= num2.intValue();
        System.out.println("Enter the num1:");
        num3=new BigInteger(sc.nextLine());
        int n3= num3.intValue();
        System.out.println("Enter the Adder/Multiplier");
        String type= sc.nextLine();
        CalculatorInterface calculator =new Calculator();


        UserInterface user = new User(n1,n2,n3,type);
        if(user.getCalculatorType().equals("Adder")){
            CalculatorInterface adder= new Adder("Ad1");
            CalculatorInterface[] array= user.getCalculatorInterfaces();
            array[0]=adder;
            array[0].getResult();
            array[0].getUser();
//            adder.setNum1(user.getNum1());
//            adder.setNum2(user.getNum2());
//            adder.setNum3(user.getNum3());
            adder.setUser(user);
           // user.setAdder(adder);
            System.out.println("Override "+array[0].compute());
            System.out.print("OverLoad");
            System.out.print(" "+array[0].calculate(n1));
            System.out.print(" "+array[0].calculate(n1,n2));
            System.out.print(" "+array[0].calculate(n1,n2,n3));
        }
        else{
            CalculatorInterface multiplier= new Multiplier("Mul1");
            CalculatorInterface[] array= user.getCalculatorInterfaces();
            array[1]=multiplier;
            array[1].getResult();
            array[1].getUser();
            multiplier.setUser(user);
            System.out.println("Override "+array[1].compute());
            System.out.print("Overload");
            System.out.print(" "+array[1].calculate(n1));
            System.out.print(" "+array[1].calculate(n1,n2));
            System.out.print(" "+array[1].calculate(n1,n2,n3));


        }


    }
}
