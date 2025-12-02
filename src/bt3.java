import java.util.Scanner;

public class bt3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = sc.nextInt();
        n = n < 0 ? -n : n;
        int sum = 0;
        int temp = n;
        while(temp > 0){
            sum += temp % 10;
            temp /= 10;
        }
        System.out.println("Total number in n: " + sum);
    }
}
