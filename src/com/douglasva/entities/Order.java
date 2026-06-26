package com.douglasva.entities;

import com.douglasva.enums.OrderStatus;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private Client client;
    private LocalDateTime moment;
    private OrderStatus status;
    private List<OrderItem> items = new ArrayList<>();

    public Order(Client client, OrderStatus status) {
        this.moment = LocalDateTime.now();
        this.status = status;
        this.client = client;
    }

    public LocalDateTime getMoment() {
        return moment;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public Double total() {
        double sum = 0.0;
        for (OrderItem item : items) {
            sum += item.subTotal();
        }
        return sum;
    }

    public String toString() {

        StringBuilder sb = new StringBuilder();

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        sb.append("ORDER SUMMARY:\n");
        sb.append("Order moment: ").append(moment.format(fmt)).append("\n");
        sb.append("Order status: ").append(status).append("\n");
        sb.append("Client: ").append(client).append("\n");

        sb.append("Order items:\n");

        for (OrderItem item : items) {
            sb.append(item.getProduct().getName())
                    .append(", $")
                    .append(item.getProduct().getPrice())
                    .append(", Quantity: ")
                    .append(item.getQuantity())
                    .append(", Subtotal: $")
                    .append(item.subTotal())
                    .append("\n");
        }

        sb.append("Total price: $")
                .append(String.format("%.2f", total()));

        return sb.toString();
    }

}
