/*
prbl stmt : Accept height and width from user and calculate rectangle area
 */
import java.util.Scanner;

class Area
{
    public static  double RectangleArea(float fNo1, float fNo2)
    {
        double dRet = fNo1 * fNo2;

        return dRet;
    }
}

public class program10_2 
{
    public static void main(String[] args) {
        float fWidth = 0.0f;
        float fheight = 0.0f;
        double dAns = 0.0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter width of rectangle : ");
        fWidth = scanner.nextFloat();

        System.out.println("Enter height of rectangle : ");
        fheight = scanner.nextFloat();

        dAns = Area.RectangleArea(fWidth, fheight);

        System.out.println("Area of rectangle is : "+ dAns);

        
    }    
}
