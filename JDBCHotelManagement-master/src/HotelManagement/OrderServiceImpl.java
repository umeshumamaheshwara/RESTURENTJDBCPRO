package HotelManagement;

import java.sql.*;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {

    Scanner sc = new Scanner(System.in);

    @Override
    public void createOrder() {

        System.out.print("Enter Order ID: ");
        int orderId = sc.nextInt();

        System.out.print("Enter Customer ID: ");
        int customerId = sc.nextInt();

        try (Connection conn = ConstantClass.getConnection()) {

            PreparedStatement orderPS =
                    conn.prepareStatement("INSERT INTO orders VALUES(?,?)");
            orderPS.setInt(1, orderId);
            orderPS.setInt(2, customerId);
            orderPS.executeUpdate();

            while (true) {
                System.out.print("Enter Menu Item ID to Add (0 to stop): ");
                int itemId = sc.nextInt();

                if (itemId == 0) break;

                PreparedStatement ps =
                        conn.prepareStatement("INSERT INTO order_items VALUES(?,?)");
                ps.setInt(1, orderId);
                ps.setInt(2, itemId);
                ps.executeUpdate();
            }

            System.out.println("Order created.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    @Override
    public void viewOrders() {
        try (Connection conn = ConstantClass.getConnection()) {

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM orders");

            System.out.println("\n--- ORDERS ---");

            while (rs.next()) {
                int oid = rs.getInt("order_id");
                int cid = rs.getInt("customer_id");

                System.out.println("\nOrder ID: " + oid + ", Customer ID: " + cid);
                System.out.println("Items:");

                PreparedStatement ps = conn.prepareStatement(
                        "SELECT m.item_id, m.item_name, m.item_price " +
                                "FROM order_items oi " +
                                "JOIN menu m ON oi.item_id = m.item_id " +
                                "WHERE oi.order_id=?"
                );
                ps.setInt(1, oid);
                ResultSet items = ps.executeQuery();

                double total = 0.0;
                int count = 1;

                while (items.next()) {
                    String itemName = items.getString("item_name");
                    double price = items.getDouble("item_price");
                    total += price;

                    System.out.println(count + ". " + itemName + " - ₹" + price);
                    count++;
                }

                System.out.println("Total Bill: ₹" + total);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    @Override
    public void updateOrder() {
        System.out.print("Enter Order ID to Update: ");
        int orderId = sc.nextInt();

        System.out.println("1. Add Item");
        System.out.println("2. Remove Item");
        int ch = sc.nextInt();

        try (Connection conn = ConstantClass.getConnection()) {

            if (ch == 1) {
                System.out.print("Enter Item ID to Add: ");
                int itemId = sc.nextInt();

                PreparedStatement ps =
                        conn.prepareStatement("INSERT INTO order_items VALUES(?,?)");
                ps.setInt(1, orderId);
                ps.setInt(2, itemId);
                ps.executeUpdate();

                System.out.println("Item added.");

            } else if (ch == 2) {
                System.out.print("Enter Item ID to Remove: ");
                int itemId = sc.nextInt();

                PreparedStatement ps =
                        conn.prepareStatement("DELETE FROM order_items WHERE order_id=? AND item_id=?");
                ps.setInt(1, orderId);
                ps.setInt(2, itemId);
                ps.executeUpdate();

                System.out.println("Item removed.");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void cancelOrder() {
        System.out.print("Enter Order ID to Cancel: ");
        int orderId = sc.nextInt();

        try (Connection conn = ConstantClass.getConnection()) {

            PreparedStatement ps1 =
                    conn.prepareStatement("DELETE FROM order_items WHERE order_id=?");
            ps1.setInt(1, orderId);
            ps1.executeUpdate();

            PreparedStatement ps2 =
                    conn.prepareStatement("DELETE FROM orders WHERE order_id=?");
            ps2.setInt(1, orderId);
            ps2.executeUpdate();

            System.out.println("Order canceled.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

