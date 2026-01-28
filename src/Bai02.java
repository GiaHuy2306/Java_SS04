import java.util.Scanner;

public class Bai02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String description = "Sách giáo khoa Toán lớp 12, Kệ: A1-102, tình trạng mở";

        if (description.contains("Kệ:")) {
            int start = description.indexOf("Kệ:") + 4;
            int end = description.indexOf(" ", start);

            String location = description.substring(start, end);

            String newDescription = description.replace("Kệ", "Vị trí lưu trữ");

            System.out.println("Vị trí tìm thấy: " + location);
            System.out.println("Mô tả mới: " + newDescription);
        }
    }
}
