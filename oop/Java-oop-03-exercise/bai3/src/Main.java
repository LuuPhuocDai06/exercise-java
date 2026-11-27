public class Main {
    // hàm main.
    public static void main(String[] args){
        Student s1 = new Student("123", "Nguyen Van A", 3.12);
        System.out.println(s1.describe());

        Teacher t1 = new Teacher("321", "Nguyen Van Cuu", "Lập trình hướng ngoại");
        System.out.println(t1.describe());

        // vì sao Person nên là abstract class chứ không phải interface? (Gợi ý: nó có gì mà interface không có được?)
        // Vì trong class Student và class Teacher đều có chung field la id và name nên abstract Person là lựa chọn hợp lý nhất
        // Cũng vì interface nó không có field chỉ có method thôi
        // Với lại Person là class chung chung nó chia sẽ cho class Student và Teacher đc
        // còn interface nó chỉ là bản hợp đồng dùng nó để tạo ra method để cho class implements thôi

        // Kiểm tra bản thân: new Person("1", "An") báo lỗi gì?
        // Nó in ra lỗi Person is abstract; cannot be instantiated
        // vì class abstract không trực tiếp tạo ra đối tượng đc.
    }
}