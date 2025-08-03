/*
 * Main.java
 * Adi Avraham
 * June 21st, 2025
 * This is the main class for the Java OO Shapes Program.
 * It provides a menu-driven interface for creating various shapes and calculating their areas or volumes.
 */

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.lang.Character;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy 'at' h:mm a");
        boolean isRunning = true;
        boolean continueChoiceValid = false;

        System.out.println("*********Welcome to the Java OO Shapes Program **********");

        while (isRunning) {
            
            // Reset continueChoiceValid for each iteration
            continueChoiceValid = false;

            // Display options
            System.out.println("Select an option from the menu below:");
            System.out.println("1. Create a Circle");
            System.out.println("2. Create a Rectangle");
            System.out.println("3. Create a Square");
            System.out.println("4. Create a Triangle");
            System.out.println("5. Create a Sphere");
            System.out.println("6. Create a Cube");
            System.out.println("7. Create a Cone");
            System.out.println("8. Create a Cylinder");
            System.out.println("9. Create a Torus");
            System.out.println("10. Exit the program");

            // Actually do something based on the user's choice then output the area or
            // volume as appropriate
            System.out.print("Please enter your choice (1-10): ");

            // Read the user's choice
            switch (scanner.nextInt()) {
                case 1:
                    System.out.println("You have selected: Circle");
                    System.out.print("Enter the radius of the Circle: ");
                    double radius = getInput();
                    Circle circle = new Circle(radius);
                    System.out.println("Area: " + circle.area());
                    break;
                case 2:
                    System.out.println("You have selected: Rectangle");
                    System.out.print("Enter the length of the Rectangle: ");
                    double length = getInput();
                    System.out.print("Enter the width of the Rectangle: ");
                    double width = getInput();
                    Rectangle rectangle = new Rectangle(length, width);
                    System.out.println("Area: " + rectangle.area());
                    break;
                case 3:
                    System.out.println("You have selected: Square");
                    System.out.print("Enter the side length of the Square: ");
                    double side = getInput();
                    Square square = new Square(side);
                    System.out.println("Area: " + square.area());
                    break;
                case 4:
                    System.out.println("You have selected: Triangle");
                    System.out.print("Enter the base of the Triangle: ");
                    double base = getInput();
                    System.out.print("Enter the height of the Triangle: ");
                    double height = getInput();
                    Triangle triangle = new Triangle(base, height);
                    System.out.println("Area: " + triangle.area());
                    break;
                case 5:
                    System.out.println("You have selected: Sphere");
                    System.out.print("Enter the radius of the Sphere: ");
                    double sphereRadius = getInput();
                    Sphere sphere = new Sphere(sphereRadius);
                    System.out.println("Volume: " + sphere.volume());
                    break;
                case 6:
                    System.out.println("You have selected: Cube");
                    System.out.print("Enter the side length of the Cube: ");
                    double cubeSide = getInput();
                    Cube cube = new Cube(cubeSide);
                    System.out.println("Volume: " + cube.volume());
                    break;
                case 7:
                    System.out.println("You have selected: Cone");
                    System.out.print("Enter the radius of the Cone: ");
                    double coneRadius = getInput();
                    System.out.print("Enter the height of the Cone: ");
                    double coneHeight = getInput();
                    Cone cone = new Cone(coneRadius, coneHeight);
                    System.out.println("Volume: " + cone.volume());
                    break;
                case 8:
                    System.out.println("You have selected: Cylinder");
                    System.out.print("Enter the radius of the Cylinder: ");
                    double cylinderRadius = getInput();
                    System.out.print("Enter the height of the Cylinder: ");
                    double cylinderHeight = getInput();
                    Cylinder cylinder = new Cylinder(cylinderRadius, cylinderHeight);
                    System.out.println("Volume: " + cylinder.volume());
                    break;
                case 9:
                    System.out.println("You have selected: Torus");
                    System.out.print("Enter the major radius of the Torus: ");
                    double majorRadius = getInput();
                    System.out.print("Enter the minor radius of the Torus: ");
                    double minorRadius = getInput();
                    Torus torus = new Torus(majorRadius, minorRadius);
                    System.out.println("Volume: " + torus.volume());
                    break;
                case 10:
                    System.out.println("Exiting the program. Thank you for using the Java OO Shapes Program!");
                    isRunning = false;
                    continueChoiceValid = true;
                    LocalDateTime now = LocalDateTime.now();
                    String formattedDateTime = now.format(formatter);
                    System.out.println("Current date and time: " + formattedDateTime);
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }

            if (isRunning != false) {
                System.out.println("Would you like to continue? Y or N");
            }

            while (continueChoiceValid == false) {

                char input = scanner.next().charAt(0);
                char continueChoice = Character.toUpperCase(input);
                if (continueChoice == 'N') {
                    isRunning = false;
                    LocalDateTime now = LocalDateTime.now();
                    String formattedDateTime = now.format(formatter);
                    System.out.println("Exiting the program. Thank you for using the Java OO Shapes Program. Today is "
                            + formattedDateTime);
                    continueChoiceValid = true;
                } else if (continueChoice != 'Y') {
                    System.out.println("Invalid input. Please enter 'Y' or 'N'.");
                } else {
                    continueChoiceValid = true;
                }
            }

        }

        scanner.close();

    }

    public static double getInput() {

        double input = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                input = scanner.nextDouble();
                validInput = true;
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear the invalid input
            }
        }

        return input;

    }

}