package Travel_Tourism;

import java.sql.*;
import java.util.Scanner;

public class TravelTourismConsole {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== TRAVEL & TOURISM MANAGEMENT SYSTEM =====");
            System.out.println("1. View Destinations");
            System.out.println("2. Book a Tour");
            System.out.println("3. View Bookings");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewDestinations();
                    break;
                case 2:
                    bookTour();
                    break;
                case 3:
                    viewBookings();
                    break;
                case 4:
                    System.out.println("Thank you for using the system!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // ================= VIEW DESTINATIONS =================
    static void viewDestinations() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM destinations";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n--- Available Destinations ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + ". " +
                        rs.getString("name") +
                        " | Location: " + rs.getString("location") +
                        " | Price: ₹" + rs.getDouble("price")
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= BOOK TOUR =================
    static void bookTour() {
        sc.nextLine(); // clear buffer
        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();

        viewDestinations();
        System.out.print("Enter destination ID to book: ");
        int destId = sc.nextInt();

        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO bookings (customer_name, destination_id) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, customerName);
            ps.setInt(2, destId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Booking successful! Stored in database.");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= VIEW BOOKINGS =================
    static void viewBookings() {
        try {
            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT b.booking_id, b.customer_name, d.name, d.price " +
                    "FROM bookings b JOIN destinations d ON b.destination_id = d.id";

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n--- All Bookings ---");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                        "Booking ID: " + rs.getInt("booking_id") +
                        ", Customer: " + rs.getString("customer_name") +
                        ", Destination: " + rs.getString("name") +
                        ", Price: ₹" + rs.getDouble("price")
                );
            }

            if (!found) {
                System.out.println("No bookings found.");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
