package exchange;

public class Main {
    public static void main(String[] args) {
        LimitOrder a = new LimitOrder("satvik", Side.BUY, 10, 10.5);
        LimitOrder b = new LimitOrder("palak", Side.SELL, 50, 10.5);
        LimitOrder c = new LimitOrder("ranveer", Side.BUY, 30, 10.5);
        System.out.println(a);
        System.out.println(b);

        a.fill(10);
        b.fill(10);
        System.out.println("After matching 10 units:");
        System.out.println(a + " filled: " + a.isFilled());
        System.out.println(b + " filled: " + b.isFilled());
        System.out.println(c + " filled: " + c.isFilled());
    }
}
