 /*
Function Name : DisplayPattern
Description : odd factorial of given number
Input : 5 
output : 15  (5 * 3 * 1)
Author : Shweta
date : 11-11-2026
*/
import  java.util.Scanner;

class Factorial
{
    public void Evenfactorial(int iNo)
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
        System.out.println("Even Factorial multiplication is : " + iAns);
    }
}

public class program9_4 {
    public static void main(String A[]) 
    {
        int iValue = 0;
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter number : ");
        iValue = scanner.nextInt();

        Factorial factorial = new Factorial();
        factorial.Evenfactorial(iValue);
    }
}
 