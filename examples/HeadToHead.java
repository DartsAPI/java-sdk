import com.dartsapi.DartsAPI;
import com.dartsapi.Response;
import com.dartsapi.Row;
import java.util.Map;

/** Two players' record against each other. The endpoint is on the free key; a paid plan reads the whole rivalry. */
public class HeadToHead {
    public static void main(String[] args) {
        DartsAPI darts = new DartsAPI();
        String[] names = args.length == 2 ? args : new String[] {"Luke Littler", "Luke Humphries"};
        String[] ids = new String[2];
        for (int i = 0; i < 2; i++) {
            // Several people can share a name, so the one with most matches is taken.
            long most = -1;
            for (Row p : darts.players.search(names[i], Map.of("limit", 20)).rows()) {
                long played = p.has("matches") ? p.whole("matches") : 0;
                if (played > most) {
                    most = played;
                    ids[i] = p.text("player_id");
                }
            }
            if (ids[i] == null) {
                System.err.println("No player found for " + names[i]);
                return;
            }
        }
        Response rivalry = darts.players.headToHead(ids[0], ids[1]);
        for (Row p : rivalry.data().rows("players")) System.out.printf("%-26s %d wins, %d legs%n", p.text("name"), p.whole("wins"), p.whole("legs"));
        for (Row m : rivalry.items(10)) {
            System.out.printf("%s  %s %d - %d  %s%n", m.text("played_on"), m.text("winner.name"), m.whole("winner.score"), m.whole("loser.score"), m.text("event.name"));
        }
    }
}
