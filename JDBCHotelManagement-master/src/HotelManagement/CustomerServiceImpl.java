package HotelManagement;

import java.sql.*;
import java.util.Scanner;

public class CustomerServiceImpl implements CustomerService {

    Scanner sc = new Scanner(System.in);

    @Override
    public void addCustomer() {
        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Phone: ");
        String phone = sc.next();
        while (!phone.matches("\\d{10}")) {
            System.out.println("Invalid Phone Number! Enter 10 digits only:");
            phone = sc.next();
        }

        try (Connection conn = ConstantClass.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO customer VALUES (?,?,?)");

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, phone);

            System.out.println(ps.executeUpdate() + " customer added.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void viewCustomers() {
        try (Connection conn = ConstantClass.getConnection()) {

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM customer");

            System.out.println("\n--- CUSTOMERS ---");
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("customer_id") +
                                ", Name: " + rs.getString("customer_name") +
                                ", Phone: " + rs.getString("customer_phonenumber")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void updateCustomer() {
        System.out.print("Enter Customer ID to Update: ");
        int id = sc.nextInt();

        System.out.print("Enter New Name: ");
        String name = sc.next();

        System.out.print("Enter New Phone: ");
        String phone = sc.next();

// Validate phone number
        while (!phone.matches("\\d{10}")) {
            System.out.println("Invalid Phone Number! Enter 10 digits only:");
            phone = sc.next();
        }


        try (Connection conn = ConstantClass.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE customer SET customer_name=?, customer_phonenumber=? WHERE customer_id=?");

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setInt(3, id);

            System.out.println(ps.executeUpdate() + " customer updated.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void deleteCustomer() {
        System.out.print("Enter Customer ID to Delete: ");
        int id = sc.nextInt();

        try (Connection conn = ConstantClass.getConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM customer WHERE customer_id=?");

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() + " customer deleted.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

