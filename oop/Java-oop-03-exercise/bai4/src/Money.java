public record Money(int amount, String currency) {
    public Money add(Money money){
        if (!money.currency.equals(currency)) throw new IllegalArgumentException("Currency không đồng nhất");

        return new Money(Math.addExact(money.amount, amount), currency);
    }

    public Money subtract(Money money){
        if (!money.currency.equals(currency)) throw new IllegalArgumentException("Currency không đồng nhất");
        if (amount < money.amount) throw new IllegalArgumentException("So tien không hợp lệ");
        return new Money(Math.subtractExact(amount, money.amount), currency);
    }

    static Money zero(String currency){
        return new Money(0,currency);
    }

    @Override
    public String toString() {
        return amount+" "+currency;
    }
}
