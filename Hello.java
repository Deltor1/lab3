import java.util.Random;

public class Hello
{
    public static void main( String argv[] )
    {
        // Generate a random course number between 100 and 100000
        Random random = new Random();
        int courseNumber = random.nextInt(99901) + 100; // 99901 + 100 = 100001, so range is 100-100000
        
        // If a command line argument is provided, use it as the course number
        if (argv.length > 0) {
            try {
                courseNumber = Integer.parseInt(argv[0]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid course number provided. Using random number: " + courseNumber);
            }
        }
        
        System.out.println("Hello CSCI " + courseNumber + "!");
        
        // Additional functionality: print multiple course numbers
        printCourseNumbers();
    }
    
    // Method to print multiple course numbers
    public static void printCourseNumbers() {
        System.out.println("\nAvailable CSCI courses:");
        int[] courseNumbers = {1000, 2000, 3000, 4000, 4485, 5000};
        
        for (int number : courseNumbers) {
            System.out.println("CSCI " + number);
        }
    }
}
