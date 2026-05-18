package example;

public class btvn1 {
    public static class Student {
        private int id;
        private String name;
        private int age;

        public Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        public static void main(String[] args) {

            Student student1 = new Student(1, "Nguyễn Văn A", 20);
            Student student2 = new Student(2, "Trần Thị B", 21);
            Student student3 = new Student(3, "Lê Văn C", 19);

            System.out.println("Thông tin sinh viên:");
            System.out.println("ID: " + student1.id + ", Tên: " + student1.name + ", Tuổi: " + student1.age);
            System.out.println("ID: " + student2.id + ", Tên: " + student2.name + ", Tuổi: " + student2.age);
            System.out.println("ID: " + student3.id + ", Tên: " + student3.name + ", Tuổi: " + student3.age);
        }
    }
}
