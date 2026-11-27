import java.util.List;

public class Main{

    // hàm main.
    public static void main(String[] args){
        Student[] s1 = {new Student("Nguyen Van A", "123", 3.12), new Student("Nguyen Van B", "124", 3.56),
                        new Student("Nguyen Van c", "321", 3.87)};

        Teacher[] t1 = {new Teacher("Nguyen Van T1", "OOP"), new Teacher("Nguyen Van T2", "DSA"),
                        new Teacher("Nguyen Van T3", "DDA")};

       Describable.printAll(List.of(s1));
       Describable.printAll(List.of(t1));


        for (Student i  : s1){
            System.out.println(i.shortInfo());
        }

        for (Teacher i  : t1){
            System.out.println(i.shortInfo());
        }

        // Vì sao thêm default method không làm Student bị lỗi biên dịch
        // Đây cũng là cơ chế của nó luôn default method giúp thêm method mới vào interface mà class hiện tại đang implements mà không bị lỗi biên dịch
        // Lấy trường hợp method sort được thêm vào list nếu không có default thì tất cả các class implements đã hàng loạt kêu lỗi rồi.

        // Gọi Describable.printAll(...) được, còn student.printAll(...) thì sao? Thử.
        // dùng student để gọi cái hàm printAll trong interface Describable thì không đc
        // Vì printAll là hàm static mà ta static thì không cho lớp con overrive
    }
}