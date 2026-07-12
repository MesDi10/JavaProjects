package polymorphism;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class HackerRank {
    public static void SecondMain() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of query: ");
        int q=sc.nextInt();
        long[] ar=new long[q];
        for(int i=0; i<q; i++)
        {
            System.out.println("Enter number");
            String num=sc.next();
            try{
                long value=Long.parseLong(num);
                System.out.println(value+" can be fitted in:");
                if (value >= Byte.MIN_VALUE && value <= Byte.MAX_VALUE) {
                    System.out.println("* byte");
                }
                if (value >= Short.MIN_VALUE && value <= Short.MAX_VALUE) {
                    System.out.println("* short");
                }
                if (value >= Integer.MIN_VALUE && value <= Integer.MAX_VALUE) {
                    System.out.println("* int");
                }
                if (value >= Long.MIN_VALUE && value <= Long.MAX_VALUE) {
                    System.out.println("* long");
                }
            }
            catch (NumberFormatException e){
                System.out.println(num+" can't be fitted anywhere.");
            }
        }
        }
    }
