package model.entities;

public class OrderItem {
    private Integer quantity;
    private Double price;

    private Pruduct pruduct;

    public OrderItem(Integer quantity, Double price, Pruduct pruduct) {
        this.quantity = quantity;
        this.price = price;
        this.pruduct = pruduct;
    }

    public Pruduct getPruduct() {
        return pruduct;
    }

    public void setPruduct(Pruduct pruduct) {
        this.pruduct = pruduct;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double subTotal(){
        return quantity * price;
    }

    @Override
    public String toString() {
        return pruduct.getName() + ", " + pruduct.getPrice() + " Quantity: " + getQuantity() + ", Subtotal: $" + subTotal();
    }
}
