import java.util.*;
import java.util.stream.Collectors;
enum Side {
    BUY, SELL;
    int sign() {
        return this == BUY ? 1 : -1;
    }
}
record Trade(String symbol, Side side, int qty, long pricePaise) {
    Trade {
        Objects.requireNonNull(symbol);
        Objects.requireNonNull(side);
        if (qty <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (pricePaise <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
    }
    int signedQuantity() {
        return side.sign() * qty;
    }
    long valuePaise() {
        return (long) qty * pricePaise;
    }
}
public class TradeSummariser {
    static void summarise(List<String> rows) {
        Map<String, List<Trade>> groupedTrades =
            rows.stream()
                .skip(1)
                .filter(row -> !row.isBlank())
                .map(row -> row.split(","))
                .map(parts -> new Trade(
                    parts[0].trim(),
                    Side.valueOf(parts[1].trim()),
                    Integer.parseInt(parts[2].trim()),
                    Math.round(Double.parseDouble(parts[3].trim()) * 100)
                ))
                .collect(Collectors.groupingBy(
                    Trade::symbol,
                    TreeMap::new,
                    Collectors.toList()
                ));
        groupedTrades.forEach((symbol, trades) -> {
            int net = trades.stream()
                .mapToInt(Trade::signedQuantity)
                .sum();
            long totalValuePaise = trades.stream()
                .mapToLong(Trade::valuePaise)
                .sum();
            System.out.printf(
                "%s net=%d value=%.2f%n",
                symbol,
                net,
                totalValuePaise / 100.0
            );
        });
    }
}
