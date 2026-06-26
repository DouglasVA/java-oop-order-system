package com.douglasva.order.application;

import com.douglasva.entities.Client;
import com.douglasva.entities.Order;
import com.douglasva.entities.OrderItem;
import com.douglasva.entities.Product;
import com.douglasva.enums.OrderStatus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter client data: ");
        System.out.print("\nName: ");
        String name = sc.nextLine();
        System.out.print("E-mail: ");
        String email = sc.nextLine();
        System.out.print("Birth Date (DD/MM/yyyy): ");
        String birthDateText = sc.nextLine();

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate birthDate = LocalDate.parse(birthDateText, dtf);

        Client client = new Client(name, email, birthDate);

        System.out.println("Enter order data: ");
        System.out.print("Status: ");
        OrderStatus status = OrderStatus.valueOf(sc.nextLine());

        System.out.print("How many items to this order? ");
        Integer itemsQuantity = sc.nextInt();
        sc.nextLine();

        Order order = new Order(client, status);

        for (int i = 0; i < itemsQuantity; i++) {
            System.out.printf("Enter #%d item data:%n", i + 1);
            System.out.print("Product name: ");
            String productName = sc.nextLine();

            System.out.print("Product price: ");
            Double price = sc.nextDouble();

            System.out.print("Quantity: ");
            Integer quantity = sc.nextInt();

            sc.nextLine();

            Product product = new Product(productName, price);
            OrderItem item = new OrderItem(quantity, product);

            order.addItem(item);

        }

        System.out.println(order);

        sc.close();

    }

}