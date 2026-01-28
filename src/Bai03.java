public class Bai03 {
    public static void main(String[] args) {

        String[] transactions = {"BK001-20/01", "BK005-21-01", "BK099-22/01"};

        // Dùng String
        long start1 = System.currentTimeMillis();

        String sumaryTransaction1 = "Ngày tạo: " + java.time.LocalDate.now() + "\n";

        for (int i = 0; i < transactions.length; i++) {
            sumaryTransaction1 += transactions[i];
        }

        long end1 = System.currentTimeMillis();

        // Dùng StringBuilder()
        long start2 = System.currentTimeMillis();
        StringBuilder sumaryTransaction2 = new StringBuilder();

        sumaryTransaction2.append("Ngày tạo: ").append(java.time.LocalDate.now()).append("\n");

        for (int i = 0; i < transactions.length; i++) {
            sumaryTransaction2.append("Giao dịch: ").append(transactions[i]).append("\n");
        }

        System.out.println("--- BÁO CÁO MƯỢN SÁCH ---");
        System.out.println(sumaryTransaction2.toString());

        long end2 = System.currentTimeMillis();

        System.out.println("Thời gian dùng StringBuilder: "
                + (end2 - start2) + " ms");
        System.out.println("Thời gian dùng String: " + (end1 - start1) + " ms");
    }
}
