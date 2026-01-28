public class Bai02 {
    public static void main(String[] args) {
        String description = "Sách giáo khoa toán lớp 12 , kệ A1-102, tình trạng mới";
        String key = "kệ";
        System.out.println("Chuỗi ban đầu : " +description);
        boolean check = description.contains(key);
        System.out.println("từ khóa kệ có xuất hiện : " + check);
        String newDescription = description.replace(key,"Vị trí lưu trữ");
        System.out.println("Chuỗi mới : " + newDescription);
    }
}
