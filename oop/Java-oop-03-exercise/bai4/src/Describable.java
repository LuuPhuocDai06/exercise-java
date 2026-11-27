import java.util.List;

public interface Describable {
    public String describe();

    default String shortInfo(){
        String s = describe();
        return s.length() <= 20 ? s.substring(0, 20) : "...";
    }

    default String info(){
        return describe();
    }

    // hàm printAll.
    static void printAll(List<? extends Describable> list){
        for (Describable x : list){
            System.out.println(x.describe());
        }
    }
}