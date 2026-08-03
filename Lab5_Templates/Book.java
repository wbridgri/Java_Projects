import java.util.Arrays;

public class Book implements Comparable<Book> {
    private String title;
    private int rating;

    public Book(String title, int rating) {
        this.title = title;
        this.rating = rating;
    }

    @Override
    public int compareTo(Book other) {
        // TODO: Implement comparison by rating
        return Integer.compare(this.rating, other.rating);
    }

    public String toString() {
        return title + " (" + rating + ")";
    }

    public static void main(String[] args) {
        // TODO: Add test code here
        Book[] books = {
            new Book("Book A", 5),
            new Book("Book B", 2),
            new Book("Book C", 4)
        };

        System.out.println("Before: " + Arrays.toString(books));

        Arrays.sort(books);

        System.out.println("After: " + Arrays.toString(books));


    }
}
