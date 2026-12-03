package exchange;
import java.util.*;

    public class AskComparator implements Comparator<LimitOrder> {
        public int compare(LimitOrder a, LimitOrder b) {
            if (a.getPrice() < b.getPrice()) return -1;
            if (a.getPrice() > b.getPrice()) return 1;
            return a.getId() - b.getId();
        }
    }

