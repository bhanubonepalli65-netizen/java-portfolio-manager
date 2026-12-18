
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<String> rows = Arrays.asList(
            "Symbol,Side,Quantity,Price",
            "TCS,BUY,10,3500",
            "INFY,BUY,20,1500",
            "TCS,SELL,4,3600",
            "INFY,SELL,5,1600"
        );

        TradeSummariser.summarise(rows);
    }
}
