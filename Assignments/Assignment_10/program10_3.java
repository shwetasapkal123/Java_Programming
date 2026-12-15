/*
prblm statement : Accept value in Kilometer from user and convert it into meter
 1KM = 1000meter
*/

import java.util.Scanner;

class Conversion
{
    public static  int ConvertKMtoM(int fNo1)
    {
        int Meter = fNo1 * 1000;

        return Meter;
    }
}

public class program10_3 
{
    public static void main(String[] args) {
        int iValue = 0, iRet = 0;

        Scanner scanner = new Scanner(System.in);

        System.err.println("Enter distance in kilometer : ");
        iValue = scanner.nextInt();

        iRet = Conversion.ConvertKMtoM(iValue);            

        System.err.println(iValue + "KM into meter is  : "+ iRet +"m");

        
    }    
}
