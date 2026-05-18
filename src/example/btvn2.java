package example;

public class btvn2 {
    public static class Book {
        private String title;
        private String author;
        private double price;

        public Book(String title, String author, double price) {
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public static void main(String[] args) {
            Book book1 = new Book("Lập trình Java cơ bản", "Nguyễn Văn A", 150000);
            Book book2 = new Book("Clean Code", "Robert C. Martin", 250000);
            Book book3 = new Book("Design Patterns", "Gang of Four", 320000);

            System.out.println("Thông tin các cuốn sách:");
            System.out.println("Tiêu đề: " + book1.title + ", Tác giả: " + book1.author + ", Giá: " + book1.price + " VNĐ");
            System.out.println("Tiêu đề: " + book2.title + ", Tác giả: " + book2.author + ", Giá: " + book2.price + " VNĐ");
            System.out.println("Tiêu đề: " + book3.title + ", Tác giả: " + book3.author + ", Giá: " + book3.price + " VNĐ");
        }
    }
}