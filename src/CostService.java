import java.math.BigDecimal;

public class CostService {
    public BigDecimal calculateRouteCost(Tour tour) {
        return tour.getPrice();
    }
}
