public class PatternTest extends FacadeExample {
    public static void main(String[] args) throws Exception {
        java.util.List<String> sent = new java.util.ArrayList<>();
        Checkout c = new Checkout(s -> !s.isEmpty(), s -> s.equals("book"), sent::add);
        assert !c.placeOrder("") && !c.placeOrder("pen") && c.placeOrder("book");
        assert sent.equals(java.util.Collections.singletonList("book"));
        System.out.println("Tests passed");
    }
}
