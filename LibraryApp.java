import java.util.ArrayList;

class BookCopy {
    String title; boolean available = true;
    BookCopy(String title) { this.title = title; }
}

class LibraryMember {
    String name; ArrayList<BookCopy> borrowed = new ArrayList<>();
    LibraryMember(String name) { this.name = name; }

    void borrow(BookCopy book) {
        if (book.available) { borrowed.add(book); book.available = false; }
    }
}

class LibraryHall {
    ArrayList<LibraryMember> members = new ArrayList<>();
    void addMember(LibraryMember m) { members.add(m); }

    void printBorrowingMembers() {
        for (LibraryMember m : members) {
            if (!m.borrowed.isEmpty()) {
                System.out.print(m.name + " borrowed: ");
                for (BookCopy b : m.borrowed) System.out.print(b.title + " ");
                System.out.println();
            }
        }
    }
}

public class LibraryApp {
    public static void main(String[] args) {
        BookCopy b1 = new BookCopy("Java");
        BookCopy b2 = new BookCopy("Python");

        LibraryMember m1 = new LibraryMember("Alice");
        LibraryMember m2 = new LibraryMember("Bob");

        LibraryHall hall = new LibraryHall();
        hall.addMember(m1); hall.addMember(m2);

        m1.borrow(b1); m2.borrow(b2);
        hall.printBorrowingMembers();
    }
}
