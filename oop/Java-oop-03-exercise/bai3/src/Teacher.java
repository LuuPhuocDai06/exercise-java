public class Teacher extends Person implements Describable{
    private String subject;

    public Teacher(String id, String name, String subject) {
        super(id, name);
        this.subject = subject;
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
}