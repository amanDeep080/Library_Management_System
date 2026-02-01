public class LibraryBook extends BookItem {

    private boolean isAvailable;
    private String issuedTo;
    private String description;

    public LibraryBook(String title, int bookId, String author) {
        super(title, bookId, author);
        this.description = "No description provided.";
        this.isAvailable = true;
        this.issuedTo = "None";
    }

    public LibraryBook(String title, int bookId, String author, String description) {
        super(title, bookId, author);
        this.description = description;
        this.isAvailable = true;
        this.issuedTo = "None";
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    @Override
    public void displayBookDetails() {
        System.out.println("Title: " + title);
        System.out.println("Book ID: " + bookId);
        System.out.println("Author: " + author);
        System.out.println("Description: " + description);
        System.out.println("Available: " + isAvailable);
        System.out.println("Issued To: " + issuedTo);
        System.out.println();
    }

    public void issueBook(String studentName) {
        if (isAvailable) {
            isAvailable = false;
            issuedTo = studentName;
            System.out.println(title + " issued to " + studentName);
        } else {
            System.out.println(title + " is already issued to " + issuedTo);
        }
    }

    public void issueBook(String studentName, int issueDurationDays) {
        issueBook(studentName);

        if (!isAvailable && issueDurationDays > MAX_ISSUE_DAYS) {
            System.out.println("Warning: issue days is more than " + MAX_ISSUE_DAYS);
        }
    }

    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            issuedTo = "None";
            System.out.println(title + " returned.");
        } else {
            System.out.println(title + " is already available.");
        }
    }
}
