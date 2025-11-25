package HotelManagement;

import java.sql.*;
import java.util.Scanner;

public class MenuServiceImpl implements MenuService {

    Scanner sc = new Scanner(System.in);

    @Override
    public void addMenuItem() {
        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Category: ");
        String category = sc.next();

        try (Connection conn = ConstantClass.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO menu VALUES (?,?,?,?)");

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, price);
            ps.setString(4, category);

            System.out.println(ps.executeUpdate() + " item added.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void viewMenuItems() {
        try (Connection conn = ConstantClass.getConnection()) {

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM menu");

            System.out.println("\n--- MENU ITEMS ---");
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("item_id") +
                                ", Name: " + rs.getString("item_name") +
                                ", Price: " + rs.getDouble("item_price") +
                                ", Category: " + rs.getString("item_category")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void updateMenuItem() {
        System.out.print("Enter Item ID to Update: ");
        int id = sc.nextInt();

        System.out.print("Enter New Name: ");
        String name = sc.next();

        System.out.print("Enter New Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter New Category: ");
        String category = sc.next();

        try (Connection conn = ConstantClass.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE menu SET item_name=?, item_price=?, item_category=? WHERE item_id=?");

            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setString(3, category);
            ps.setInt(4, id);

            System.out.println(ps.executeUpdate() + " item updated.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void deleteMenuItem() {
        System.out.print("Enter Item ID to Delete: ");
        int id = sc.nextInt();

        try (Connection conn = ConstantClass.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM menu WHERE item_id=?");

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() + " item deleted.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

