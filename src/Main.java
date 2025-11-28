public class Main {
    public static void main(String[] args) {
        // Library 인스턴스화
        Library library = new Library();

        // 책 3권 등록
        library.registerBook(new Book("dsds", "sfsfsfs"));
        library.registerBook(new Book("ds22", "sfs26234s"));
        library.registerBook(new Book("ds12", "sfs455fs"));

        // 책 찾아서 대여
        library.borrowSearchBook("dsds");

        // 책 반납
        library.returnBook("sgsgs");

    }
}

