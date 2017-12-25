import java.util.function.*;

public class FacadeExample {
    static class Checkout {
        final Predicate<String> stock, approve;
        final Consumer<String> ship;

        Checkout(Predicate<String> stock, Predicate<String> approve, Consumer<String> ship) {
            this.stock = stock;
            this.approve = approve;
            this.ship = ship;
        }

        boolean placeOrder(String item) {
            if (!stock.test(item) || !approve.test(item)) return false;
            ship.accept(item);
            return true;
        }
    }

    public static void main(String[] args) throws Exception {
        new Checkout(s -> true, s -> true, System.out::println).placeOrder("book");
    }
}
