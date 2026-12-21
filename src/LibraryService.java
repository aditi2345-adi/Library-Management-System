import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibraryService {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    private final Map<Integer, Integer> issuedBooks = new HashMap<>(); // bookId -> memberId
    private int nextBookId = 1;
    private int nextMemberId = 1;

    public Book addBook(String title, String author) {
        Book book = new Book(nextBookId++, title, author);
        books.add(book);
        return book;
    }

    public Member registerMember(String name) {
        Member member = new Member(nextMemberId++, name);
        members.add(member);
        return member;
    }

    public List<Book> getAllBooks() { return books; }
    public List<Member> getAllMembers() { return members; }

    public boolean issueBook(int bookId, int memberId) {
        Book book = findBook(bookId);
        Member member = findMember(memberId);
        if (book == null || member == null || book.isIssued()) {
            return false;
        }
        book.setIssued(true);
        issuedBooks.put(bookId, memberId);
        return true;
    }

    public boolean returnBook(int bookId) {
        Book book = findBook(bookId);
        if (book == null || !book.isIssued()) {
            return false;
        }
        book.setIssued(false);
        issuedBooks.remove(bookId);
        return true;
    }

    public List<Book> searchBooks(String keyword) {
        List<Book> result = new ArrayList<>();
        String query = keyword.toLowerCase();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(query)
                    || book.getAuthor().toLowerCase().contains(query)) {
                result.add(book);
            }
        }
        return result;
    }

    private Book findBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) return book;
        }
        return null;
    }

    private Member findMember(int id) {
        for (Member member : members) {
            if (member.getId() == id) return member;
        }
        return null;
    }
}
