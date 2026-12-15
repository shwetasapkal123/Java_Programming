/*
prbl stmt : accept radious from user and calculate area of circle
*/
import java.util.Scanner;

class Area
{
    public static  double CircleArea(float fNo, float fPi)
    {
        double dRet = (fPi * fNo * fNo);

        return dRet;
    }
}

public class program10_1 
{
    public static void main(String[] args) {
        float radious = 0.0f;
        float PI = 3.14f;
        double dAns = 0.0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter radius of circle : ");
        radious = scanner.nextFloat();

        dAns = Area.CircleArea(radious, PI);

        System.out.println("Area of circle is : "+ dAns);

        
    }    
}
