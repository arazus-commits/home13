import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Product apple = new Product(155, "Яблоко", 150, "Фрукты");
        Product pear = new Product(158, "Груша", 155, "Фрукты");
        System.out.println(apple);
        System.out.println(pear);

        System.out.println(apple.equals(pear)); //тест

        Product[] basket = new Product[2];
        basket[0] = apple;
        basket[1] = pear;
        Product[] basket2 = {
                new Product(1, "Телефон", 1000, "Электроника"),
                new Product(2, "Планшет", 2000, "Электроника")
        };
        Order Client = new Order("Алена ", basket);
        Order Client2 = new Order("Олег ", basket2);
        System.out.println(Client);
        System.out.println(Client2);
        System.out.println(basket.equals(basket2));



    }
}