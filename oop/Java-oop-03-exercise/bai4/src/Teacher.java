public class Teacher extends Person implements Describable, Payable{
    private String subject;
    private final Money luong;

    public Teacher(String id, String name, String subject, Money luong) {
        super(id, name);
        this.subject = subject;
        this.luong = luong;
    }

    public Money getLuong() {
        return luong;
    }


    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String describe() {
        return String.format("Vai trò: %s - ID: %s - Tên %s - Môn dạy: %s", getRole(), getId(), getName(), subject);
    }

    @Override
    public String shortInfo() {
        return "GV: " + getName();
    }

    @Override
    public String getRole() {
        return "Giảng viên";
    }

    @Override
    public Money getSalary() {
        return luong;
    }

    @Override
    public String info() {
        return Describable.super.info() + " - "+Payable.super.info();
    }
}