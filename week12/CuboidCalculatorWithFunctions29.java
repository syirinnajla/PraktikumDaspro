package week12;

import java.util.Scanner;

public class CuboidCalculatorWithFunctions29 {

    static int calculateArea(int length, int width) {
        int area = length * width;
        return area;
    }

    static int calculateVolume(int height, int a, int b) {
        int volume = calculateArea(a, b) * height;
        return volume;
    }

    static int calculateCuboidSurfaceArea(int length, int width, int height) {
        return 2 * (calculateArea(length, width)
                + calculateArea(length, height)
                + calculateArea(width, height));
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int length, width, height;

        System.out.print("Enter the length: ");
        length = input.nextInt();

        System.out.print("Enter the width: ");
        width = input.nextInt();

        System.out.print("Enter the height: ");
        height = input.nextInt();

        int area = calculateArea(length, width);
        System.out.println("The area of the rectangle is " + area);

        int volume = calculateVolume(height, length, width);
        System.out.println("The volume of the cuboid is " + volume);

        int surfaceArea = calculateCuboidSurfaceArea(length, width, height);
        System.out.println("The surface area of the cuboid is " + surfaceArea);

        input.close();
    }
}

