import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Cart {
    private final String currency;
    private final List<CartLine> lines;

    public Cart(String currency, List<CartLine> lines){
        if (currency == null) throw new NullPointerException("rong");
        if (lines == null) throw new NullPointerException("ds rong");
        this.currency = currency;
        this.lines = List.copyOf(lines);
    }

    public Cart(String currency){
        if (currency == null) throw new NullPointerException("rong");
        this.currency = currency;
        this.lines = List.of();
    }

    public String getCurrency() {
        return currency;
    }

    public List<CartLine> getLines() {
        return lines;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cart cart = (Cart) o;
        return Objects.equals(currency, cart.currency) && Objects.equals(lines, cart.lines);
    }

    @Override
    public int hashCode() {
        return Objects.hash(currency, lines);
    }

    // ham add them hang vao gio.
    public Cart add(String sku, int qty, Money unitPrice){
        if (qty < 0) throw new IllegalArgumentException("So luong khong duoc so am");
        if (sku == null) throw new NullPointerException("Ten vat pham khong duoc trong");
        List<CartLine> next = new ArrayList<>();
        boolean found = false;

        for (CartLine i : lines){
            // mon hang no khach mua lai.
            if (sku.equals(i.sku())){
                next.add(new CartLine(i.sku(), qty + i.qty(), i.unitPrice()));
                found = true;
            }
            // mon hang khac.
            else {
                next.add(i);
            }
        }
        // truong hop hang rong.
        if (!found){
            next.add(new CartLine(sku, qty, unitPrice));
        }
        return new Cart(currency, next);
    }

    // ham xoa vat pham.
    public Cart remove(String sku){
        if (sku == null) throw new NullPointerException("Ten vat pham khong dc de rong");
        List<CartLine> next = new ArrayList<>(lines);
        next.removeIf(cl -> cl.sku().equals(sku));
        if (next.size() == lines.size()){
            System.out.println("Vat pham khong ton tai trong danh sach!");
        }
        return new Cart(currency, next);
    }

    // ham tinh tong gia.
    public Money total(){
        Money t = Money.zero(currency);
        for (CartLine x : lines){
           t = t.add(x.subtotal());
        }
        return t;
    }
}