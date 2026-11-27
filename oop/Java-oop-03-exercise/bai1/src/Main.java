public class Main{
    // hàm main
    public static void main(String[] args){
        Student a = new Student("Nguyen Van A", "1234", 3.12);
        Teacher t = new Teacher("Nguyen Van Thay", "Lập trình hướng đối tượng");
        System.out.println(a.describe());
        System.out.println(t.describe());

        // Quên public ở method describe() trong class thì lỗi gì? Thử rồi ghi lại thông báo lỗi.
        // Hầu như không có lỗi vì không thêm public java nó cũng tự hiểu đó là method kiểu public.

        // Có viết được Describable d = new Describable(); không? Vì sao?
        // Không, vì cũng như abstract không thể trực tiếp tự tạo ra đối tượng.
    }
}