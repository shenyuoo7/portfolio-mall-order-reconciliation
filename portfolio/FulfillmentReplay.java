import java.util.*;
import java.util.concurrent.*;

public class FulfillmentReplay {
    enum Kind { PAY, SHIP, CANCEL }
    record Event(String eventId, String orderId, String sku, int qty, Kind kind) {}

    private final Map<String, Event> events = new HashMap<>();
    private final Map<String, Event> orders = new HashMap<>();
    private final Map<String, Integer> shippedBySku = new HashMap<>();

    synchronized void accept(Event event) {
        var duplicate = events.get(event.eventId());
        if (duplicate != null) {
            if (!duplicate.equals(event)) throw new IllegalArgumentException("Conflicting callback");
            return;
        }
        if (event.qty() <= 0) throw new IllegalArgumentException("Invalid quantity");
        var previous = orders.get(event.orderId());
        if (event.kind() == Kind.PAY ? previous != null :
            previous == null || previous.kind() != Kind.PAY ||
            !previous.sku().equals(event.sku()) || previous.qty() != event.qty())
            throw new IllegalStateException("Invalid transition");
        if (event.kind() == Kind.SHIP) shippedBySku.merge(event.sku(), event.qty(), Math::addExact);
        orders.put(event.orderId(), event);
        events.put(event.eventId(), event);
    }

    synchronized int discrepancy(String sku, int starting, int counted) {
        return starting - shippedBySku.getOrDefault(sku, 0) - counted;
    }

    public static void main(String[] args) throws Exception {
        var engine = new FulfillmentReplay();
        var payment = new Event("PAY-1", "O-1", "SKU-1", 2, Kind.PAY);
        var pool = Executors.newFixedThreadPool(2);
        try {
            var a = pool.submit(() -> engine.accept(payment));
            var b = pool.submit(() -> engine.accept(payment));
            a.get();
            b.get();
        } finally { pool.shutdownNow(); }
        engine.accept(new Event("SHIP-1", "O-1", "SKU-1", 2, Kind.SHIP));
        if (engine.events.size() != 2 || engine.discrepancy("SKU-1", 10, 8) != 0
            || engine.discrepancy("SKU-1", 10, 9) != -1) throw new AssertionError("Reconciliation");
        System.out.println("2 unique events; expected stock 8; discrepancy 0 against count 8");
    }
}
