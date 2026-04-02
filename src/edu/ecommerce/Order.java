package edu.ecommerce;

public class Order {

    private String orderId;
    private String customerName;
    private double total;

    // constructor
    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }

    // INNER CLASS
    public class OrderItem {
        private String productName;
        private double price;
        private int quantity;

        public OrderItem(String productName, double price, int quantity) {
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public double getSubtotal() {
            return price * quantity;
        }

        public String getProductName() {
            return productName;
        }

        public int getQuantity() {
            return quantity;
        }
    }

    // hitung total semua item
    public double hitungTotal(OrderItem[] items) {
        total = 0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    // tampilkan rincian
    public void tampilkanRincian(OrderItem[] items) {
        System.out.println("Order ID : " + orderId);
        System.out.println("Customer : " + customerName);
        System.out.println("Rincian:");

        for (OrderItem item : items) {
            System.out.println(
                    item.getProductName() + " x" + item.getQuantity() +
                            " = " + item.getSubtotal()
            );
        }

        System.out.println("Total : " + total);
    }
}