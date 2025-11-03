import java.util.Arrays;
import java.util.Objects;

public class Order {
    private String customer;
    private Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return "Покупатель: " + customer + ", корзина: " + Arrays.toString(basket);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {          // Быстрая проверка на сам объект
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {   // Проверка типа объекта
            return false;
        }
        Order other = (Order) obj;
        // Проверяем поле customer
        if (!customer.equals(other.customer)) {
            return false;
        }
        // Проверка корзины на null
        if ((basket == null && other.basket != null)
                || (other.basket == null && basket != null)) {
            return false;
        }
        // Если оба массива null, считаем их равными
        if (basket == null && other.basket == null) {
            return true;
        }
        if (basket.length != other.basket.length) {
            return false;
        }
        for (int i = 0; i < basket.length; i++) {
            if (!Objects.equals(basket[i], other.basket[i])) {
                return false;
            }
        }
        return true;
    }
}
