import java.util.Scanner;

public class ProductBonusDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many products? ");
        int n = sc.nextInt();
        sc.nextLine();

        Product_Bonus[] products = new Product_Bonus[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Product name: ");
            String name = sc.nextLine();

            System.out.print("Stock: ");
            int stock = sc.nextInt();
            sc.nextLine();

            products[i] = new Product_Bonus(name, stock);
        }
        while (true) {
            System.out.print("\nEnter product name to buy (Q to quit): ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("Q")) break;

            boolean found = false;

            for (Product_Bonus p : products) {
                if (p.getName().equalsIgnoreCase(input)) {
                    found = true;
                    p.buyOne();
                    break;
                }
            }
            if (!found) {
                System.out.println("No such product!");
            }
        }
        System.out.println("\nFinal Stock Information:");
        for (Product_Bonus p : products) {
            p.printInfo();
        }
    }
}
