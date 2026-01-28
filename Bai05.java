import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Bai05 {
    public static void main(String[] args) {
        String[] logs = {"2024-05-20 | User: NguyenVanA | Action: BORROW | BookID: BK12345"};
        String regex = "(\\d{4}-\\d{2}-\\d{2})\\s\\|\\sUser:\\s(\\w+)\\s\\|\\sAction:\\s(BORROW|RETURN)\\s\\|\\sBookID:\\s(BK\\d+)";
        Pattern pattern = Pattern.compile(regex);
        int countBorrow = 0;
        int countReturn = 0;
        for (int i = 0; i < logs.length; i++) {
            Matcher matcher = pattern.matcher(logs[i]);
            if (matcher.find()) {
                String ngay = matcher.group(1);
                String nguoiDung = matcher.group(2);
                String hanhDong = matcher.group(3);
                String maSach = matcher.group(4);
                System.out.println("Ngày: " + ngay);
                System.out.println("Người dùng: " + nguoiDung);
                System.out.println("Hành động: " + hanhDong);
                System.out.println("Mã sách: " + maSach);
                System.out.println("----------------------");
                if (hanhDong.equals("BORROW")) {
                    countBorrow++;
                } else if (hanhDong.equals("RETURN")) {
                    countReturn++;
                }
            }
        }
        System.out.println("Tổng số lượt mượn  " + countBorrow);
        System.out.println("Tổng số lượt trả  " + countReturn);
    }
}
