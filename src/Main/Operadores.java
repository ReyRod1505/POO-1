package Main;

public class Operadores {
    public static void main(String[] args) {
        int num1, num2;
        num1 = 3;
        num2 = 10;

        String Num1 = "" + num1;
        String Num2 = "" + num2;

        System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
        System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));

        System.out.println(num1 + " / " + num2 + " = " + ((float) num1 / (float) num2));
        System.out.println(Num1 + " + " + Num2 + " = " + (Num1 + Num2));

        System.out.println(num1 + " % " + num2 + " = " + (num1 % num2));
        System.out.println(num1 + " < " + num2 + " = " + (num1<num2));
        System.out.println(num1 + " > " + num2 + " = " + (num1>num2));
        System.out.println(num1 + " <= " + num2 + " = " + (num1<=num2));
        System.out.println(num1 + " >= " + num2 + " = " + (num1>=num2));
        System.out.println(num1 + " == " + num2 + " = " + (num1==num2));
        System.out.println(num1 + " != " + num2 + " = " + (num1!=num2));
    }
}
