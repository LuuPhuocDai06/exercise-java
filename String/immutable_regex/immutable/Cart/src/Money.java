import java.util.List;

public record Money(int amount, String currency) {

    // ham them tien vao.
    public Money add(Money money){
        if (!currency.equals(money.currency)) throw new IllegalArgumentException("Menh gia khong giong nhau.");
        return new Money(Math.addExact(amount, money.amount), currency);
    }

    // ham rut tien.
    public Money subtract(Money money){
        if (!currency.equals(money.currency)) throw new IllegalArgumentException("Menh gia khong giong nhau.");
        if (amount < money.amount) throw new IllegalArgumentException("Khong du so tien de rut");
        return new Money(Math.subtractExact(amount, money.amount), currency);
    }

    // ham nhan so tien.
    public Money mutiply(int factor){
        if (factor < 0) throw new IllegalArgumentException("khong hop le!");
        return new Money(Math.multiplyExact(amount, factor), currency);
    }

    // ham reset lai so tien.
    public static Money zero(String currency){
        return new Money(0, currency);
    }

    // ham tinh tong so tien giao dich.
    public static Money sum(String currency, List<Money> monies){
        Money total = zero(currency);
        for (Money i : monies){
            total = total.add(i);
        }
        return total;
    }

    @Override
    public String toString() {
        return amount+" "+currency;
    }
}