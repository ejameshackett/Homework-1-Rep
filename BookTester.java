public class BookTester {
    public static void main(String[] args) {
        Book book1 = new Book("The Heart of The Betrayed", "Crime");
        Book book2 = new Book("One of a Kind", "Science Fiction");

        System.out.println(book1);
        System.out.println(book2);

        Book[] booksArray = new Book[2];
        booksArray[0] = book1;
        booksArray[1] = book2;

        for (int i = 0; i < booksArray.length; i++) {
            System.out.println(booksArray[i]);
        }
    }
}