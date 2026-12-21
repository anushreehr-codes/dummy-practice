import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the values of a and b");
    int a=sc.nextInt();
    int b=sc.nextInt();
    add(a,b);
    mul(a,b);
    sub(a,b);
       
    }
    public static void add(int a,int b){

        //i made the fix using the practice-branch
        int sum=a+b;
        System.out.println(sum);
    }
    public static void mul(int a,int b){
        int product=a*b;
        System.out.println(product);
    }
    public static void sub(int a,int b){
        int diff=a-b;
        System.out.println(diff);
    }

}
