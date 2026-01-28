import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Bai06 {
    public static void main(String[] args) {
        String review = "Cuốn sách này rất tệ, nội dung thật ngu ngốc và không đáng đọc";

        String[] blacklist = {"tệ", "ngu ngốc", "không đáng"};

        String regex = "(?i)\\b(tệ|ngu ngốc|không đáng)\\b";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(review);

        StringBuffer result = new StringBuffer();

        while (matcher.find()) {
            String badword = matcher.group();
            String stars = "*".repeat(badword.length());
            matcher.appendReplacement(result, stars);
        }
        matcher.appendTail(result);

        String filteredReview = result.toString();

        if (filteredReview.length() > 200) {
            int cutIndex = filteredReview.lastIndexOf(" ", 200);
            StringBuilder sb = new StringBuilder();
            sb.append(filteredReview.substring(0, cutIndex));
            sb.append("...");
            filteredReview = sb.toString();
        }

        System.out.println(filteredReview);
    }
}
