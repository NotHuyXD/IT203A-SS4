import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CardValidator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập mã thẻ: ");
        String cardID = scanner.nextLine();

        String regex = "^[A-Z]{2}\\d{4}\\d{5}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(cardID);

        if (matcher.matches()) {
            System.out.println("Mã thẻ hợp lệ!");
        } else {
            if (!cardID.matches("^[A-Z]{2}.*")) {
                System.out.println("Lỗi: Thiếu tiền tố hoặc tiền tố không viết hoa (ví dụ: TV).");
            } else if (!cardID.matches("^[A-Z]{2}\\d{4}.*")) {
                System.out.println("Lỗi: Năm vào học không hợp lệ (phải gồm đúng 4 chữ số).");
            } else {
                System.out.println("Lỗi: Phần mã ngẫu nhiên không hợp lệ (phải gồm đúng 5 chữ số ở cuối).");
            }
        }

        scanner.close();
    }
}