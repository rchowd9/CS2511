import java.time.Instant;
import java.time.Duration;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Record the start time
        Instant startTime = Instant.now();

        System.out.println("Press 'R' to stop the timer.");

        // Wait for the user to press 'R'
        while (true) {
            if (scanner.nextLine().equalsIgnoreCase("R")) {
                break; // Exit the loop if 'R' is pressed
            }
        }

        // Calculate the elapsed time
        Instant endTime = Instant.now();
        Duration duration = Duration.between(startTime, endTime);
        long seconds = duration.getSeconds();

        System.out.println("Elapsed time in seconds: " + seconds);

        scanner.close();
    }
}
