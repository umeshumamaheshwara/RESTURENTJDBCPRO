package HotelManagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MenuService menuService = new MenuServiceImpl();
        CustomerService customerService = new CustomerServiceImpl();
        OrderService orderService = new OrderServiceImpl();

        while (true) {
            System.out.println("\n===== RESTAURANT MANAGEMENT =====");
            System.out.println("1. Menu Item Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Order Management");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    while (true) {
                        System.out.println("\n--- Menu Item Management ---");
                        System.out.println("1. Add Item");
                        System.out.println("2. View Items");
                        System.out.println("3. Update Item");
                        System.out.println("4. Delete Item");
                        System.out.println("5. Back");
                        System.out.print("Enter choice: ");
                        int ch = sc.nextInt();

                        switch (ch) {
                            case 1 -> menuService.addMenuItem();
                            case 2 -> menuService.viewMenuItems();
                            case 3 -> menuService.updateMenuItem();
                            case 4 -> menuService.deleteMenuItem();
                            case 5 -> { continue; }
                            default -> System.out.println("Invalid");
                        }
                        break;
                    }
                    break;

                case 2:
                    while (true) {
                        System.out.println("\n--- Customer Management ---");
                        System.out.println("1. Add Customer");
                        System.out.println("2. View Customers");
                        System.out.println("3. Update Customer");
                        System.out.println("4. Delete Customer");
                        System.out.println("5. Back");
                        int ch = sc.nextInt();

                        switch (ch) {
                            case 1 -> customerService.addCustomer();
                            case 2 -> customerService.viewCustomers();
                            case 3 -> customerService.updateCustomer();
                            case 4 -> customerService.deleteCustomer();
                            case 5 -> { continue; }
                            default -> System.out.println("Invalid");
                        }
                        break;
                    }
                    break;

                case 3:
                    while (true) {
                        System.out.println("\n--- Order Management ---");
                        System.out.println("1. Create Order");
                        System.out.println("2. View Orders");
                        System.out.println("3. Update Order");
                        System.out.println("4. Cancel Order");
                        System.out.println("5. Back");
                        int ch = sc.nextInt();

                        switch (ch) {
                            case 1 -> orderService.createOrder();
                            case 2 -> orderService.viewOrders();
                            case 3 -> orderService.updateOrder();
                            case 4 -> orderService.cancelOrder();
                            case 5 -> { continue; }
                            default -> System.out.println("Invalid");
                        }
                        break;
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}

