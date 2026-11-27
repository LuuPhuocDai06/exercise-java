import java.util.List;

public interface Payable {
    Money getSalary();

    default String info(){
        return "Lương: "+getSalary();
    }

    static Money totalSalary(List<? extends Payable> list, String currency){
        Money total = Money.zero(currency);
        for (Payable x : list){
            total = total.add(x.getSalary());
        }
        return total;
    }
}
