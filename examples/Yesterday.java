import com.dartsapi.DartsAPI;
import com.dartsapi.Row;

/** Every match finished yesterday. Works on the free key. */
public class Yesterday {
    public static void main(String[] args) {
        DartsAPI darts = new DartsAPI();
        for (Row m : darts.matches.yesterday().items()) {
            System.out.printf("%-40s %s %d - %d %s%n", m.text("event.name"), m.text("winner.name"), m.whole("winner.score"), m.whole("loser.score"), m.text("loser.name"));
        }
    }
}
