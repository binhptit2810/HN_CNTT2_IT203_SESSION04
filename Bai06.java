import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Bai06{
    public static void main(String[] args) {
        String review = "Cuốn sách này rất tệ, nội dung thật là ngu ngốc và không đáng đọc.";
        String[] blacklist = {"tệ", "ngu ngốc", "không đáng"};
        for (int i = 0; i < blacklist.length; i++) {
            String word = blacklist[i];
            Pattern pattern = Pattern.compile(word, Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(review);
            StringBuffer sb = new StringBuffer();
            while (matcher.find()) {
                String foundWord = matcher.group();
                String stars = "";
                for (int j = 0; j < foundWord.length(); j++) {
                    stars += "*";
                }
                matcher.appendReplacement(sb, stars);
            }
            matcher.appendTail(sb);
            review = sb.toString();
        }
        // 3. Nếu review quá dài
        if (review.length() > 200) {
            int cutIndex = review.lastIndexOf(" ", 200);
            if (cutIndex == -1) {
                cutIndex = 200;
            }
            StringBuilder shortReview = new StringBuilder();
            shortReview.append(review.substring(0, cutIndex));
            shortReview.append("...");
            review = shortReview.toString();
        }
        System.out.println("Review sau khi xử lý:");
        System.out.println(review);
    }
}
