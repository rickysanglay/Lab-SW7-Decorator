import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class CoffeeShop {
    public static void main(String[] args) {
        Coffee blackCoffee = new BlackCoffee();
        Coffee withMilk = new Milk(blackCoffee);
        Coffee withCaramel = new CaramelSyrup(blackCoffee);
        Coffee milkThenCaramel = new CaramelSyrup(withMilk);
        Coffee caramelThenMilk = new Milk(withCaramel);
        Coffee doubleMilk = new Milk(withMilk);

        Coffee[] orders = {
            blackCoffee, withMilk, withCaramel, milkThenCaramel, caramelThenMilk, doubleMilk
        };

        PrintWriter output = new PrintWriter(System.out, true, StandardCharsets.UTF_8);
        output.println("=== Brewtiful Coffee Orders ===");
        for (Coffee order : orders) {
            output.printf(Locale.US, "%s - \u20B1%.2f%n", order.getDescription(), order.getCost());
        }
    }
}
