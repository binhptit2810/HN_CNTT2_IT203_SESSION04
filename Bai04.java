public class Bai04 {
    public static void main(String[] args) {
        String cardID = "TV202312345";
        // Regex tổng
        String regexFull = "^TV\\d{4}\\d{5}$";
        if (cardID.matches(regexFull)) {
            System.out.println("Mã thẻ hợp lệ!");
        } else {
            // Kiểm tra từng lỗi cụ thể
            if (!cardID.startsWith("TV")) {
                System.out.println("Thiếu tiền tố TV");
            }
            else if (!cardID.substring(2, 6).matches("\\d{4}")) {
                System.out.println("Năm không hợp lệ");
            }
            else if (!cardID.substring(6).matches("\\d{5}")) {
                System.out.println("5 ký tự cuối không hợp lệ");
            }
            else {
                System.out.println("Mã thẻ sai định dạng");
            }
        }
    }
}
