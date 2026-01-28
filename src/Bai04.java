import java.util.Scanner;
import java.util.regex.Pattern;

public class Bai04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your cardID: ");
        String cardID = input.nextLine();

        if (!cardID.matches("^[A-Z]{2}.*")) {
            System.out.println("Thiếu tiền tố TV");
        }else if (!cardID.matches("^[A-Z]{2}\\d{4}.*")) {
            System.out.println("Năm không hợp lệ");
        }else {
            System.out.println("Mã thẻ hợp lệ");
        }
    }
}
