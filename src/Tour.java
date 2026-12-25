public class Tour {
    private final String name;
    private final String season;

    private double price;

    public Tour(String name, String season) {
        this.name = name;
        this.season = season;
    }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getName() { return name; }
    public String getSeason() { return season; }

    private int durationDays = 1;
    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int days) {
        if (days < 1) throw new IllegalArgumentException("days < 1");
        this.durationDays = days;
    }
}
