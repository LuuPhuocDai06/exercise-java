public class Student extends Person implements Describable{
    private double GPA;

    public Student(String id, String name, double GPA) {
        super(id, name);
        this.GPA = GPA;
    }

    @Override
    public String getRole() {
        return "Sinh viên";
    }

    public double getGPA() {
        return GPA;
    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }

    @Override
    public String describe() {
        return String.format("Vai trò: %s - ID: %s - Tên %s - Điểm GPA: %.2f", getRole(), getId(), getName(), GPA);
    }

    @Override
    public String info() {
        return Describable.super.info();
    }

}