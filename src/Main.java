import java.util.Scanner;


public class Main {

    //recursion method for all numbers in an array
    public static int myRecursion(int[] numbers, int count){
        // check base case
        if(count == numbers.length){
            return 1;
        }
        // recursion step
        return  numbers[count] * myRecursion(numbers, count + 1);
    }


    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        int [] fiveNumbers = new int[5];



        // get five numbers
        System.out.println("Please Enter Five Numbers ");
        for(int i = 0; i < fiveNumbers.length; i++){
            System.out.println("Enter number " + (i + 1) + ": ");
            fiveNumbers[i] = scnr.nextInt();
        }

        // product of 5 numbers
        System.out.println("Product of all five numbers: " + myRecursion(fiveNumbers, 0));

        scnr.close();
    }
}


/*
Using recursion, create a program that allows a user to enter five numbers. The program will then provide the product of all five numbers using recursive methods.

 */