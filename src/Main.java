//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product product1 = new Product(10, "Апельсин", 30, "Фрукты и овощи");
        Product product2 = new Product(15, "Груша", 10, "Фрукты и овощи");

        Product[] products = {product1, product2};
        Order order1 = new Order("Алексей", products);
        Order order2 = new Order("Олег", products);

        System.out.println(product2.equals(product1));
        System.out.println(order1.toString());

        System.out.println(order1.equals(order2));

    }
}