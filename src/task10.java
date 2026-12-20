import java.util.Scanner;

class Book {
    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }
}

public class task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().trim().split(" ");
            int year = Integer.parseInt(parts[parts.length - 1]);
            String author = parts[parts.length - 2];

            String title = parts[0];
            for (int j = 1; j < parts.length - 2; j++) {
                title += " " + parts[j];
            }

            Book b = new Book(title, author, year);
            if (b.year > 2000) {
                System.out.println(b.title + " " + b.author + " " + b.year);
            }
        }
    }
}