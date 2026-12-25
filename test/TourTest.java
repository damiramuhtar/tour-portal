import java.math.BigDecimal;

public class TourTest {
    static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError("FAIL: " + name);
        System.out.println("OK: " + name);
    }

    public static void main(String[] args) {
        Tour tour = new Tour("Charyn Canyon", "summer");
        tour.setPrice(new BigDecimal("25000"));
        tour.setDurationDays(2);
        RouteService routes = new RouteService();
        routes.add(tour);
        CostService cost = new CostService();

        check(tour.getDurationDays() == 2, "duration");
        check(routes.search("charyn").size() == 1, "search");
        check(routes.filterBySeason("winter").isEmpty(), "season filter");
        check(cost.calculateRouteCost(tour, new BigDecimal("5000"), new BigDecimal("3000"))
                .compareTo(new BigDecimal("33000")) == 0, "route cost");
        check(TourStatus.PLANNED.canChangeTo(TourStatus.ACTIVE), "planned -> active");
        check(!TourStatus.ARCHIVED.canChangeTo(TourStatus.ACTIVE), "archived is final");
        System.out.println("ALL TESTS PASSED");
    }
}
