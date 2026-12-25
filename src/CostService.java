import java.math.BigDecimal;

public class CostService {
    public BigDecimal calculateRouteCost(Tour tour, BigDecimal transportCost) {
        return tour.getPrice().add(transportCost);
    }
}
