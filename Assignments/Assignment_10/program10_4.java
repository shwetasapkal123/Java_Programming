/*
prblm statement : Accept temp in fahranheit and convert it into celsicus
1 celsicus = (fahranheit -32) * (5/9)
 1KM = 1000meter
*/

import java.util.Scanner;

class Conversion
{
    public static  double ConvertFtoCel(float fNo1)
    {
        double celsicus = 0.0;
        celsicus = ((fNo1 - 32 ) * (5.0/9.0));

        return celsicus;
    }
}

public class program10_4 
{
    public static void main(String[] args) {
        float iValue = 0.0f;
        double iRet = 0.0;

        Scanner scanner = new Scanner(System.in);

        System.err.println("Enter temperature in fahranheit : ");
        iValue = scanner.nextFloat();

        iRet = Conversion.ConvertFtoCel(iValue);            

        System.err.println(iValue + "fahraneit into celcius is : " + iRet + "c");

        
    }    
}
