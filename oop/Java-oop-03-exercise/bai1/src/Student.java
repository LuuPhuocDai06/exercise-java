public class Student implements Describable{
    private String name;
    private String id;
    private double GPA;

    public Student(String name, String id, double GPA) {
        this.name = name;
        this.id = id;
        this.GPA = GPA;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getGPA() {
        return GPA;
    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }

    @Override
    public String describe() {
        return String.format("Sinh viên: %s, ID: %s, điểm GPA: %.2f", name, id, GPA);
    }
}
