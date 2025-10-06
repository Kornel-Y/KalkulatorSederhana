package kalkulatorsederhana;

import java.util.*;
import java.lang.Math;

public class KalkulatorSederhana {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int num1;
        int num2;
        String op;
        double result = 0; // kasih nilai awal biar aman
        int i;
        int q;

        System.out.println("Simple Calculator - operators: + - * / mod ^ sqrt (q to quit)");
        op = "";
        while (!op.equals("q")) {
            System.out.print("Enter operator: ");
            op = input.next();

            if (op.equals("q")) {
                break;
            } else if (op.equals("sqrt")) {
                System.out.print("Enter number: ");
                num1 = input.nextInt();
                if (num1 < 0) {
                    System.out.println("Error: cannot take square root of negative number");
                    result = 0;
                } else {
                    result = Math.sqrt(num1);
                }
            } else {
                System.out.print("Enter first number: ");
                num1 = input.nextInt();
                System.out.print("Enter second number: ");
                num2 = input.nextInt();

                if (op.equals("+")) {
                    result = num1 + num2;
                } else if (op.equals("-")) {
                    result = num1 - num2;
                } else if (op.equals("*")) {
                    result = num1 * num2;
                } else if (op.equals("/")) {
                    if (num2 == 0) {
                        System.out.println("Error: division by zero");
                        result = 0;
                    } else {
                        result = (double) num1 / num2;
                    }
                } else if (op.equals("mod")) {
                    if (num2 == 0) {
                        System.out.println("Error: modulus by zero");
                        result = 0;
                    } else {
                        result = num1 % num2; // pakai operator modulus bawaan
                    }
                } else if (op.equals("^")) {
                    result = 1;
                    for (i = 1; i <= num2; i++) {
                        result = result * num1;
                    }
                } else {
                    System.out.println("Unknown operator");
                    continue; // skip biar gak print "Result" dengan nilai lama
                }
            }
            System.out.println("Result: " + result);
        }
    }
}
