import java.math.BigDecimal;

public class CostService {
    public BigDecimal calculateRouteCost(Tour tour, BigDecimal guideFee) {
        return tour.getPrice().add(guideFee);
    }
}
