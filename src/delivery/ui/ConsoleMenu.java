package delivery.ui;

import delivery.model.*;
import delivery.methods.*;
import delivery.service.OrderService;

import java.util.Scanner;

public class ConsoleMenu {

    private Scanner scanner;
    private OrderService orderService;

    public ConsoleMenu() {
        scanner = new Scanner(System.in);
        orderService = new OrderService();
    }

    public void start() {

        boolean running = true;

        while (running) {

            System.out.println("\n===== СЛУЖБА ДОСТАВКИ =====");
            System.out.println("1. Создать заказ");
            System.out.println("2. Показать все заказы");
            System.out.println("3. Выбрать способ доставки");
            System.out.println("4. Назначить курьера");
            System.out.println("5. Изменить статус заказа");
            System.out.println("0. Выход");

            System.out.print("Выберите пункт: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    createOrder();
                    break;

                case "2":
                    showOrders();
                    break;

                case "3":
                    chooseDelivery();
                    break;

                case "4":
                    assignCourier();
                    break;

                case "5":
                    changeOrderStatus();
                    break;

                case "0":
                    running = false;
                    System.out.println("Программа завершена.");
                    break;

                default:
                    System.out.println("Ошибка! Выберите пункт от 0 до 5.");
            }
        }
    }

    private void createOrder() {

        System.out.println("\n=== СОЗДАНИЕ ЗАКАЗА ===");

        String name = readText("Введите имя клиента: ");

        String phone = readText("Введите телефон: ");

        String address = readText("Введите адрес: ");

        Client client = new Client(name, phone);

        Order order = new Order(
                orderService.getNextId(),
                client,
                address
        );

        boolean addingItems = true;

        while (addingItems) {

            System.out.print("Название товара: ");
            String itemName = scanner.nextLine();

            int quantity;

            while (true) {
                System.out.print("Количество: ");
                quantity = readInt();

                if (quantity > 0) {
                    break;
                }

                System.out.println("Количество должно быть больше нуля!");
            }

            double price;

            while (true) {
                System.out.print("Цена товара: ");

                try {
                    price = Double.parseDouble(scanner.nextLine());

                    if (price > 0) {
                        break;
                    }

                    System.out.println("Цена должна быть больше нуля!");

                } catch (NumberFormatException e) {
                    System.out.println("Ошибка! Введите число.");
                }
            }

            OrderItem item = new OrderItem(
                    itemName,
                    quantity,
                    price
            );

            order.addItem(item);

            System.out.println("Товар добавлен!");

            System.out.print("Добавить еще товар? (да/нет): ");
            String answer = scanner.nextLine();

            if (answer.equalsIgnoreCase("нет")) {
                addingItems = false;
            }
        }

        orderService.addOrder(order);

        System.out.println("\nЗаказ успешно создан!");
        System.out.println("Номер заказа: " + order.getId());
        System.out.println("Стоимость товаров: " + order.getItemsTotal());
    }

    private void showOrders() {

        System.out.println("\n=== СПИСОК ЗАКАЗОВ ===");

        if (orderService.getAllOrders().isEmpty()) {
            System.out.println("Заказов пока нет.");
            return;
        }

        for (Order order : orderService.getAllOrders()) {

            System.out.println("\nНомер заказа: " + order.getId());
            System.out.println("Клиент: " + order.getClient().getName());
            System.out.println("Телефон: " + order.getClient().getPhone());
            System.out.println("Адрес: " + order.getAddress());

            System.out.println("Товары:");

            for (OrderItem item : order.getItems()) {
                System.out.println(
                        item.getName()
                                + " — "
                                + item.getQuantity()
                                + " шт. "
                                + "Цена: "
                                + item.getPrice()
                );
            }

            System.out.println("Стоимость товаров: " + order.getItemsTotal());
            System.out.println("Статус: " + order.getStatus());
        }
    }

    private void chooseDelivery() {

        System.out.println("\n=== ВЫБОР ДОСТАВКИ ===");

        System.out.print("Введите номер заказа: ");
        int orderId = readInt();

        Order selectedOrder = null;

        for (Order order : orderService.getAllOrders()) {
            if (order.getId() == orderId) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder == null) {
            System.out.println("Заказ не найден!");
            return;
        }

        System.out.println("1. Стандартная доставка");
        System.out.println("2. Экспресс-доставка");
        System.out.println("3. Самовывоз");

        System.out.print("Выберите способ доставки: ");
        String choice = scanner.nextLine();

        DeliveryMethod delivery = null;

        switch (choice) {
            case "1":
                delivery = new StandardDelivery();
                break;

            case "2":
                delivery = new ExpressDelivery();
                break;

            case "3":
                delivery = new PickupDelivery();
                break;

            default:
                System.out.println("Неверный выбор!");
                return;
        }

        selectedOrder.setDeliveryMethod(delivery);

        System.out.println("\nСпособ доставки выбран!");
        System.out.println("Способ: " + delivery.getName());
        System.out.println("Стоимость доставки: " + delivery.calculateCost());

        if (delivery.getEstimatedDays() == 0) {
            System.out.println("Срок: можно забрать самостоятельно");
        } else {
            System.out.println("Срок: " + delivery.getEstimatedDays() + " дн.");
        }

        System.out.println("Итоговая стоимость: " + selectedOrder.getTotalCost());
    }

    private void assignCourier() {

        System.out.println("\n=== НАЗНАЧЕНИЕ КУРЬЕРА ===");

        System.out.print("Введите номер заказа: ");
        int orderId = readInt();

        Order selectedOrder = null;

        for (Order order : orderService.getAllOrders()) {
            if (order.getId() == orderId) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder == null) {
            System.out.println("Заказ не найден!");
            return;
        }

        DeliveryMethod delivery = selectedOrder.getDeliveryMethod();

        if (delivery == null) {
            System.out.println("Сначала выберите способ доставки!");
            return;
        }

        if (!delivery.requiresCourier()) {
            System.out.println("Для самовывоза курьер не требуется.");
            return;
        }

        System.out.print("Введите имя курьера: ");
        String name = scanner.nextLine();

        System.out.print("Введите телефон курьера: ");
        String phone = scanner.nextLine();

        Courier courier = new Courier(name, phone);

        selectedOrder.setCourier(courier);

        System.out.println("Курьер успешно назначен!");
        System.out.println("Курьер: " + courier.getName());
    }

    private void changeOrderStatus() {

        System.out.println("\n=== ИЗМЕНЕНИЕ СТАТУСА ===");

        System.out.print("Введите номер заказа: ");
        int orderId = readInt();

        Order selectedOrder = null;

        for (Order order : orderService.getAllOrders()) {
            if (order.getId() == orderId) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder == null) {
            System.out.println("Заказ не найден!");
            return;
        }

        System.out.println("Текущий статус: " + selectedOrder.getStatus());

        System.out.println("\nВыберите новый статус:");
        System.out.println("1. ACCEPTED — принят");
        System.out.println("2. READY_FOR_PICKUP — готов к выдаче");
        System.out.println("3. IN_DELIVERY — в доставке");
        System.out.println("4. DELIVERED — доставлен");
        System.out.println("5. CANCELLED — отменён");

        System.out.print("Ваш выбор: ");
        String choice = scanner.nextLine();

        OrderStatus newStatus;

        switch (choice) {
            case "1":
                newStatus = OrderStatus.ACCEPTED;
                break;

            case "2":
                newStatus = OrderStatus.READY_FOR_PICKUP;
                break;

            case "3":
                newStatus = OrderStatus.IN_DELIVERY;
                break;

            case "4":
                newStatus = OrderStatus.DELIVERED;
                break;

            case "5":
                newStatus = OrderStatus.CANCELLED;
                break;

            default:
                System.out.println("Неверный выбор!");
                return;
        }

        boolean changed = selectedOrder.changeStatus(newStatus);

        if (changed) {
            System.out.println("Статус успешно изменён!");
            System.out.println("Новый статус: " + selectedOrder.getStatus());
        } else {
            System.out.println("Нельзя выполнить такой переход статуса!");
        }
    }

    private int readInt() {

        while (true) {

            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите целое число: ");
            }
        }
    }

    private String readText(String message) {

        while (true) {
            System.out.print(message);

            String text = scanner.nextLine();

            if (!text.trim().isEmpty()) {
                return text;
            }

            System.out.println("Поле не должно быть пустым!");
        }
    }
}