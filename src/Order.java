import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;
import java.util.Objects;

public class Order {
    public Order(String costomer, Product[] basket) {
        this.costomer = costomer;
        this.basket = basket;
    }
    private String costomer;
    private Product[] basket;

    public String getCostomer() {
        return costomer;
    }

    public Product[] getBasket() {
        return basket;
    }

    @Override
    public String toString() {
        return "Клиент = " + this.costomer + Arrays.toString(this.basket);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Order order = (Order) o;
        return Objects.equals(costomer, order.costomer) && Objects.equals(basket, order.basket);
    }






}
