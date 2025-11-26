// ProductBonus.java
public class Product_Bonus {
    private String name;
    private int stock;
    public Product_Bonus(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }
    public String getName() {
        return name;
    }
    public void buyOne() {
        if (stock > 0) {
            stock--;
            System.out.println(name + " purchased. Remaining stock: " + stock);
        } else {
            System.out.println("Out of stock!");
        }
    }
    public void printInfo() {
        System.out.println(name + " - Stock: " + stock);
    }
}
