/*
prblm statement : Accept area in square feet and convert it into square meter
 1 square feet = 0.0929 square meter
*/

import java.util.Scanner;

class Conversion
{
    public static  double FeetToMeter(int fNo1)
    {
        double meter = 0.0;
        meter = 0.0929 * fNo1;
        return  meter;
    }
}

public class program10_5 
{
    public static void main(String[] args) {
        int iValue = 0;
        double iRet = 0.0;

        Scanner scanner = new Scanner(System.in);

        System.err.println("Enter area in square feet : ");
        iValue = scanner.nextInt();

        iRet = Conversion.FeetToMeter(iValue);            

        System.out.printf("%d feet into meter is : %.4f m" ,iValue, iRet);

        
    }    
}
