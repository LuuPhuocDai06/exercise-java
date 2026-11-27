import java.util.List;

public class Main {
    // hàm main.
    public static void main(String[] args){
        Teacher[] t = {new Teacher("T123", "Nguyen Van Nam", "OOP", new Money(2031, "dola")),
                                   new Teacher("T124", "Nguyen Van Cuu", "DSA", new Money(2011, "dola")),
                                   new Teacher("T125", "Nguyen Van Luong", "DAA", new Money(2731, "dola"))};

        for (Teacher x : t){
            System.out.println(x.info());
        }

        System.out.println("Tong tiền lương trong ds: "+Payable.totalSalary(List.of(t), "dola"));
    }

    // Nếu Person (class cha) cũng có method info() thì khi trùng với default của interface, bên nào thắng? Thử xem.
    // Nếu vậy thì trong lớp Person thắng rồi độ ưu tiên kế thừa hình như là ai trước thì được ưu tiên trước
    // khi class Teacher kế thừa kiểu Teacher extends Person implements Payable, Describable
    // thì info của Person lại thắng nhưng nếu Person không info thi đứng ngay sau implements là interface Payable thắng và đảo ngược lại Describable trc và Describable thắng.
    // -> kết luan là độ ưu tiên theo thứ tự kế thừa Teacher extends Person implements Payable, Describable.
}