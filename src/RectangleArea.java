import java.util.Scanner;



    public class RectangleArea {

        double length;
        double width;
        double area;


        public void getData() {
            Scanner input = new Scanner(System.in);

            System.out.println("Please enter the length:");
            length = input.nextDouble();

            System.out.println("Please enter the width:");
            width = input.nextDouble();
        }


        public void computeField() {
            area = length * width;
        }


        public void fieldDisplay() {
            System.out.println("The side length is: " + length);
            System.out.println("The side width is: " + width);
            System.out.println("The area of the rectangle is: " + area);
        }
    }

