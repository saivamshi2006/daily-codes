// Day 8: Java OOP practice - managing library books
// A small example showing how separate objects keep separate data.

class LibraryBook {
    String title;
    String author;
    boolean available;

    void showDetails() {
        System.out.println("Book: " + title);
        System.out.println("Author: " + author);
        System.out.println("Available: " + available);
    }

    void borrowBook() {
        if (available) {
            available = false;
            System.out.println(title + " has been borrowed.");
        } else {
            System.out.println(title + " is already borrowed.");
        }
    }

    void returnBook() {
        available = true;
        System.out.println(title + " has been returned.");
    }
}

class Main {
    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook();
        book1.title = "Wings of Fire";
        book1.author = "A. P. J. Abdul Kalam";
        book1.available = true;

        LibraryBook book2 = new LibraryBook();
        book2.title = "The Alchemist";
        book2.author = "Paulo Coelho";
        book2.available = true;

        book1.showDetails();
        book1.borrowBook();
        book1.borrowBook();
        book1.returnBook();

        System.out.println();
        book2.showDetails();
    }
}

/*
Sample output:
Book: Wings of Fire
Author: A. P. J. Abdul Kalam
Available: true
Wings of Fire has been borrowed.
Wings of Fire is already borrowed.
Wings of Fire has been returned.

Book: The Alchemist
Author: Paulo Coelho
Available: true
*/
