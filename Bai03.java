import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Bai03{
    public static void main(String[] args) {
        String[] transactions = {"BK001-20/01", "BK005-21/01", "BK099-22/01"};
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String ngayTao = today.format(formatter);
        long startSB = System.currentTimeMillis();
        StringBuilder reportSB = new StringBuilder();


        reportSB.append("BÁO CÁO MƯỢN SÁCH\n");
        reportSB.append("Ngày tạo: ").append(ngayTao).append("\n");
        for (int i = 0; i < transactions.length; i++) {
            reportSB.append("Giao dịch: ").append(transactions[i]).append("\n");
        }
        long endSB = System.currentTimeMillis();
        long timeSB = endSB - startSB;

        // dùng string thường
        long startStr = System.currentTimeMillis();
        String reportStr = "BÁO CÁO MƯỢN SÁCH\n";
        reportStr += "Ngày tạo: " + ngayTao + "\n";

        for (int i = 0; i < transactions.length; i++) {
            reportStr += "Giao dịch: " + transactions[i] + "\n";
        }
        long endStr = System.currentTimeMillis();
        long timeStr = endStr - startStr;
        System.out.println(reportSB.toString());
        System.out.println("Số thời gian thực thi đối với StringBuilder: " + timeSB);
        System.out.println("Số thời gian thực thi đối với String: " + timeStr);
    }
}
