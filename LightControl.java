import java.util.Scanner;

public class LightControl {
    public static void main(String[] args) {
        // LightControl   ON / OFF
       Scanner sc = new Scanner (System.in);
        System.out.print("Enter the number (0 or 1): ");
        int num = sc.nextInt();

        if (num == 1) {
            System.out.println("Light is ON");
        } else if (num == 0) {
            System.out.println("Light is OFF");
        } else {
            System.out.println("Please enter only 0 or 1");
        }
    }
}
