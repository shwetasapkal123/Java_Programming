/*
Function Name : DisplayPattern
Description : Display below pattern
Input : 5
output : *  *   *   *   *   #   #   #   #   #
Author : Shweta
date : 11-11-2026
*/

import  java.util.Scanner;

class Display 
{
    public  static void  DisplayPattern(int iNo)
    {
        int iCnt = 0;

        for(iCnt= 1; iCnt <= iNo; iCnt++)
        {
            System.out.print("*\t");
        }
        for(iCnt= 1; iCnt <= iNo; iCnt++)
        {
            System.out.print("#\t");
        }
    }
}

public class program9_1 {
    public  static void main(String A[])
    {
        int iValue = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number : ");
        iValue = scanner.nextInt();

        Display.DisplayPattern(iValue);

    }
    
}