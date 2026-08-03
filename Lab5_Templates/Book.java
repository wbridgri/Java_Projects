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
        return 0;
    }

    public String toString() {
        return title + " (" + rating + ")";
    }

    public static void main(String[] args) {
        // TODO: Add test code here
    }
}
