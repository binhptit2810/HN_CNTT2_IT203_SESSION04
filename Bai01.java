public class Bai01 {
    public static void main(String[] args) {
        String title = "         lập trình Java cơ bản      ";
        String author = "đặng thanh bình";
        String type = " lập trình";
        StringBuilder sb = new StringBuilder();
        boolean upper = true;
        for (int i = 0; i < author.length(); i++) {
            char c = author.charAt(i);
            if(c== ' '){
                sb.append(c);
                upper = true;
            }else {
                if(upper){
                    sb.append(Character.toUpperCase(c));
                    upper = false;
                }else {
                    sb.append(Character.toLowerCase(c));
                }
            }
        }
        System.out.printf("[%s] - Tác giả : %s",title.toUpperCase().trim(),sb.toString());

    }
}
