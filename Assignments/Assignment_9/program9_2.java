/*
Function Name : DisplayPattern
Description : convert US doller into Indian Rupees
Input : 10
output : 700
Author : Shweta
date : 11-11-2026
*/
import  java.util.Scanner;

class DollerToRuppes{
    public static int CalculateRupees(int iNo)
    {
        int iAns = 0;

        iAns = iNo * 70;

        return  iAns;
    }
}

public class program9_2 {
    public static void main(String A[]) {

        int iValue = 0, iRet = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("enter doller value : ");
        iValue = scanner.nextInt();

        iRet = DollerToRuppes.CalculateRupees(iValue);

        System.out.println("Indian ruppes value is " + iRet);
    }
}
