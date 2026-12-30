import com.dartsapi.DartsAPI;
import com.dartsapi.Row;

/** The top of the Order of Merit today. Works on the free key. */
public class OrderOfMerit {
    public static void main(String[] args) {
        Row oom = new DartsAPI().rankings.orderOfMerit().data();
        System.out.println("Order of Merit, " + oom.text("date"));
        int shown = 0;
        for (Row r : oom.rows("table")) {
            if (++shown > 32) break;
            System.out.printf("%3d  %-28s %,12d%n", r.whole("position"), r.text("name"), r.whole("prize_money_gbp"));
        }
    }
}
