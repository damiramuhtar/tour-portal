import java.math.BigDecimal;

public class Tour {
    private final String name;
    private final String season;

    private BigDecimal price = BigDecimal.ZERO;

    public Tour(String name, String season) {
        this.name = name;
        this.season = season;
    }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) {
        if (price.signum() < 0) throw new IllegalArgumentException("price < 0");
        this.price = price;
    }

    public String getName() { return name; }
    public String getSeason() { return season; }
}
