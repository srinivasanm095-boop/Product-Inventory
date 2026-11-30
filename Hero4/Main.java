import java.sql.*;
import java.util.Scanner;

public class Main {

    static void addProduct(Scanner sc) {
        String sql = "insert into products values (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Stock Quantity: ");
            int stock = sc.nextInt();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, stock);

            if (ps.executeUpdate() > 0) {
                System.out.println("Product Added Successfully");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayProducts() {
        String sql = "select * from products";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("Product ID: " + rs.getInt("product_id"));
                System.out.println("Product Name: " + rs.getString("product_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock Quantity: " + rs.getInt("stock_quantity"));
                System.out.println("----------------------");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void updateProduct(Scanner sc) {
        String sql = "update products set price = ? where product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Price: ");
            double price = sc.nextDouble();

            ps.setDouble(1, price);
            ps.setInt(2, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Product Updated Successfully");
            } else {
                System.out.println("Product Not Found");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void deleteProduct(Scanner sc) {
        String sql = "delete from products where product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Product Deleted Successfully");
            } else {
                System.out.println("Product Not Found");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct(sc);
                    break;
                case 2:
                    displayProducts();
                    break;
                case 3:
                    updateProduct(sc);
                    break;
                case 4:
                    deleteProduct(sc);
                    break;
                case 5:
                    System.out.println("Thank You");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
