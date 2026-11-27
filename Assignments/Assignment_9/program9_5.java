/*
Function Name : 
Description : return difference between odd factorial and even factorial of given number
Input : 5 
output : 15  (5 * 3 * 1)
Author : Shweta
date : 11-11-2026
 */

import java.util.Scanner;

class Factorial{
    public int Evenfactorial(int iNo)
    {
        int iCnt = 0, iAns = 1;
        if(iNo < 0)
        {
            iNo = -iNo;
        }
        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            if((iCnt % 2) == 0)
            {
                System.out.println(iCnt);
                iAns = iAns * iCnt;
            }
        }
        System.out.println("Even Mul : "+ iAns);
        return  iAns;
    }

    public int Oddfactorial(int iNo)
    {
        int iCnt = 0, iAns = 1;
        if(iNo < 0)
        {
            iNo = -iNo;
        }
        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            if((iCnt % 2) != 0)
            {
                System.out.println(iCnt);
                iAns = iAns * iCnt;
            }
        }
        System.out.println("Odd Mul : "+ iAns);
        return iAns;
    }

}

public  class program9_5 
{
    public static void main(String A[])
    {
        int iValue = 0;
        int ERet =0;
        int ORet = 0, Result = 0;
            
            Scanner scanner = new Scanner(System.in);
            System.out.println("enter number : ");
            iValue = scanner.nextInt();

            Factorial factorial = new Factorial();
            ERet = factorial.Evenfactorial(iValue);
            ORet = factorial.Oddfactorial(iValue);
            System.out.println("Even "+ERet+"Odd " + ORet);

            Result = ERet - ORet;

            System.out.println("Differenece between even and odd factorial od number is : "+Result);
    }
    
}

