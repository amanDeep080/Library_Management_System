import java.util.ArrayList;

public class LibraryUtility {

    public static void displaySystemMessage() {
        System.out.println("Library Management System");
        System.out.println();
    }

    public static int countTotalBooks(ArrayList<LibraryBook> books) {
        return books.size();
    }

    public static void main(String[] args) {

        displaySystemMessage();

        LibraryBook b1 = new LibraryBook("Java", 101, "Divya");
        LibraryBook b2 = new LibraryBook("C++", 102, "deep", "Basics of C++");
        LibraryBook b3 = new LibraryBook("C", 103, "Kumar");

        ReferenceBook r1 = new ReferenceBook("Java Reference", 201, "Oracle");

        ArrayList<LibraryBook> books = new ArrayList<>();
        books.add(b1);
        books.add(b2);
        books.add(b3);
        books.add(r1);

        System.out.println("Total Books: " + countTotalBooks(books));
        System.out.println();

        b1.issueBook("Aman");
        b2.issueBook("Maansi", 10);
        r1.issueBook("Amandeep Kumar");

        System.out.println();
        b1.displayBookDetails();
        b2.displayBookDetails();
        b3.displayBookDetails();
        r1.displayBookDetails();

        b1.returnBook();
        System.out.println();
        b1.displayBookDetails();
    }
}
