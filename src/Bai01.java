import java.util.Scanner;

public class Bai01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten sach: ");
        String title = sc.nextLine().trim().replaceAll("\\s", " ").toUpperCase();

        System.out.print("Nhap tac gia: ");
        String author = sc.nextLine().trim().replaceAll("\\s", " ");

        System.out.print("Nhap the loai: ");
        String category = sc.nextLine();

        String[] words = author.split(" ");
        author = "";

        for(String word : words){
            author += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase() + " ";
        }
        author = author.trim();
        System.out.println("[" + title + "] " + "- Tác giả: " + author );
    }
}
