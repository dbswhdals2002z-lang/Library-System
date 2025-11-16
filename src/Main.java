public class Main {
    public static void main(String[] args) {
        Book book = new Book("감사의 의미","미상",true);
        Library library = new Library();

        // 3권의 책 만들어서 등록
        library.registerBook("대화의 중요성");
        library.registerBook("헤어지잔 말");
        library.registerBook("인사의 말");
        System.out.println("library = " + library);

        while (true) {
            System.out.println("시작");
            System.out.println("1.도서 목록 조회");
            System.out.println("2.도서 대여");
            System.out.println("3.도서 반납");
            System.out.println("종료");
            break;

        }
        }
    }
