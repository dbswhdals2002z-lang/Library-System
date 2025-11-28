import java.util.ArrayList;


public class Library {

    // 속성
    private ArrayList<Book> books; // 도서관에 여러권의 책 목록 (즉, Book 객체들)

    // 생성자
    public Library() {
        this.books = new ArrayList<>();
    }

    // 기능
    // 도서관에 책 등록하기
    public void registerBook(Book book) {
        if (book == null) {
            System.out.println("등록할 책 정보가 없습니다");
            return;
        }  // Q.add말고 save쓰면 안되나? save는 Repository,Service,Controller에서는 메서드 기능 추가 없이 가능한데 일반 자바객체에서는 메서드 기능을 추가해야하나?
        // 자바랑 스프링에서 각각의 환경 차이점인가?
        books.add(book); // 책 추가(등록)
        System.out.println("book = " + book);
    }


    // 도서관을 통해 책 검색해서 빌리기 (책 대여)
    public void borrowSearchBook(String title) {
        for (Book A : books) {
            // 사용자가 찾으려면 제목이 같다면 ?
            if (A.getTitle().equals(title)) {
                A.borrow();
                return;
            }
        }
        System.out.println("title = " + title);
    }

    // 책 반납
    public void returnBook(String title) {
        for (Book A : books) {
            if (A.getTitle().equals(title)) {
                A.returnBook();
                return;
            }
        }
        System.out.println("title = " + title);
    }


}




