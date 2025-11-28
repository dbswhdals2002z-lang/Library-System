import java.util.ArrayList;

public class Book {
    // 속성(필드값 즉 제목,저자,대여 여부가 필요한 이유는 뭘까)
    private String title; // 책을 구별하거나 검색하기 위해
    private String author; // 저자로도 책을 찾을 수 있기 때문
    private boolean isBorrowed; // 대여 가능 여부를 확인하기 위해

    // 생성자(새 책을 만들 때는 제목,저자,대여여부가 필요함)
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false; // 빌려진 상태인가
        // false -> 빌려지지않음 (새 책이니까 아직 빌린 상태는 아니니까) 즉 대여가능 상태
        // true  -> 빌려짐 (대여 불가 상태)
    }

    // 기능
    // Getter을 쓰는 이유가 뭘까 -> 책 정보를 찾을 때? 조회할때? 사용하기 위해서
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return isBorrowed;

    }

    // 기능 추가 (책을 대여하는 메서드 ,책을 반납하는 메서드)
    // 대여 메서드
    public boolean borrow() {
        if (isBorrowed) {
            System.out.println("이미 대여 중인 책입니다");
            return false; // 대여 실패
        } else {
            System.out.println("title  = " + title);
            return true; // 대여 성공
        }
    }

    // 반납 메서드
    public boolean returnBook() {
        if (!isBorrowed) {
            System.out.println("대여 중이 아닌 책입니다");
            return false; // 반납 실패
        } else {
            System.out.println("title = " + title);
            return true; // 반납 성공
        }
    }

}



