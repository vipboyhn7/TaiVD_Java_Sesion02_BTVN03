import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập vào một số nguyên N: ");

        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();

            int number = Math.abs(n);
            int sum = 0;

            while (number > 0) {
                int digit = number % 10;
                sum += digit;
                number /= 10;
            }

            System.out.printf("Tổng các chữ số của số %d là: %d\n", n, sum);

        } else {
            System.out.println("Lỗi: Dữ liệu nhập vào không hợp lệ. Vui lòng nhập số nguyên!");
        }

        scanner.close();
    }
}