import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Inventory Management System ===");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Description: ");
                    String desc = scanner.nextLine();
                    System.out.print("Quantity: ");
                    int qty = scanner.nextInt();
                    System.out.print("Price: ");
                    double price = scanner.nextDouble();

                    Product p = new Product(name, desc, qty, price);
                    manager.addProduct(p);
                    break;

                case 2:
                    List<Product> products = manager.getAllProducts();
                    if (products.isEmpty()) {
                        System.out.println("No products found.");
                    } else {
                        products.forEach(System.out::println);
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID to update: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New Name: ");
                    String uName = scanner.nextLine();
                    System.out.print("New Description: ");
                    String uDesc = scanner.nextLine();
                    System.out.print("New Quantity: ");
                    int uQty = scanner.nextInt();
                    System.out.print("New Price: ");
                    double uPrice = scanner.nextDouble();

                    Product updated = new Product(uName, uDesc, uQty, uPrice);
                    updated.setId(id);
                    manager.updateProduct(updated);
                    break;

                case 4:
                    System.out.print("Enter Product ID to delete: ");
                    int delId = scanner.nextInt();
                    manager.deleteProduct(delId);
                    break;

                case 5:
                    System.out.print("Search keyword: ");
                    String keyword = scanner.nextLine();
                    List<Product> results = manager.searchProducts(keyword);
                    if (results.isEmpty()) {
                        System.out.println("No products found.");
                    } else {
                        results.forEach(System.out::println);
                    }
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}