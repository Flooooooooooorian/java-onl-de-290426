import java.time.Instant;
import java.util.*;

public class ShopService {
    private ProductRepo productRepo = new ProductRepo();
    private OrderRepo orderRepo = new OrderMapRepo();

    public Order addOrder(List<String> productIds) {
        List<Product> products = new ArrayList<>();
        for (String productId : productIds) {
            Product productToOrder = productRepo.getProductById(productId)
                    .orElseThrow(() -> new NoSuchElementException("Product with id: " + productId + " not found!"));
            products.add(productToOrder);
        }

        Order newOrder = new Order(UUID.randomUUID().toString(), products, OrderStatus.PROCESSING, Instant.now());

        return orderRepo.addOrder(newOrder);
    }

    public List<Order> getAllOrdersByStatus(OrderStatus orderStatus) {
        return orderRepo.getOrders().stream()
                .filter(order -> order.status().equals(orderStatus))
                .toList();
    }

    public Order updateOrder(String orderId, OrderStatus status) {
        Order orderById = orderRepo.getOrderById(orderId)
                .orElseThrow(() -> new NoSuchElementException("Order with id: " + orderId + " does not exists!"));

        Order updatedOrder = orderById.withStatus(status);

        orderRepo.removeOrder(orderId);
        orderRepo.addOrder(updatedOrder);

        return updatedOrder;
    }
}
