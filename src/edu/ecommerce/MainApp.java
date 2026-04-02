package edu.ecommerce;

public class MainApp {
    public static void main(String[] args) {

        Order order = new Order("ORD001", "Andi");

        // bikin inner class (WAJIB lewat object Order)
        Order.OrderItem item1 = order.new OrderItem("Laptop", 7000000, 1);
        Order.OrderItem item2 = order.new OrderItem("Mouse", 200000, 2);
        Order.OrderItem item3 = order.new OrderItem("Keyboard", 500000, 1);

        // array item
        Order.OrderItem[] items = {item1, item2, item3};

        // hitung total
        order.hitungTotal(items);

        // tampilkan
        order.tampilkanRincian(items);
    }
}