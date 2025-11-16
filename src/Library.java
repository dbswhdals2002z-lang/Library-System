import java.util.ArrayList;
import java.util.List;

public class Library {

    // 속성
    private List<Book> bookList = new ArrayList<>();

    // 기능
    // 1.도서관에 책 등록하기
    public void registerBook(String book) {
        this.bookList = bookList;
    }

    // 2.도서관을 통해 책 조회하기(대여가능한지)
    public void checkBook(String title) {
        System.out.println("책 조회");
        if (bookList.isEmpty()) {
            System.out.println("책 조회 불가(조회할 책이 없습니다.)");
        }
    }

    // 3.도서관을 통해 책 대여하기
    public void isBorrowedBook(String title) {
        if (bookList == null) {
            System.out.println("오류(해당된 책을 찾을 수 없습니다.)");
        } else {
            System.out.println("책이 대여되었습니다");
        }

    }

    // 4.도서관을 통해 책 반납하기
    public void returnBook(String title) {
        if (bookList == null)
            System.out.println("오류(해당된 책을 찾을 수 없습니다.)");
        else {
            System.out.println("책이 반납되었습니다");
        }

    }
}

