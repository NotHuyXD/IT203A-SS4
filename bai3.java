import java.util.Scanner;

public class StringFormatter {

    public static String cleanSpaces(String input) {
        return input.trim().replaceAll("\\s+", " ");
    }

    public static String formatAuthorName(String author) {
        String[] words = author.split(" ");
        StringBuilder formattedName = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                formattedName.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase())
                        .append(" ");
            }
        }
        return formattedName.toString().trim();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập tên sách: ");
        String bookName = scanner.nextLine();

        System.out.print("Nhập tên tác giả: ");
        String author = scanner.nextLine();

        System.out.print("Nhập thể loại: ");
        String category = scanner.nextLine();

        bookName = cleanSpaces(bookName).toUpperCase();
        author = formatAuthorName(cleanSpaces(author));

        System.out.println(bookName + " - Tác giả: " + author);

        scanner.close();
    }
}