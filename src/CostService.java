import java.math.BigDecimal;

public class CostService {
    public BigDecimal calculateRouteCost(Tour tour, BigDecimal transportCost, BigDecimal guideFee) {
        return tour.getPrice().add(transportCost).add(guideFee);
    }
}
