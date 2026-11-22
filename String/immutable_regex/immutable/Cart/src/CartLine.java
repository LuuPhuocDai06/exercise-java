public record CartLine(String sku, int qty, Money unitPrice) {
    public Money subtotal(){
        return unitPrice.mutiply(qty);
    }
}