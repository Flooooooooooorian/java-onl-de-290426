import java.util.List;

public class Main {

    static void main() {
        ShopService shopService = new ShopService();

        Order order = shopService.addOrder(List.of("1"));
        System.out.println(order);
    }
}
