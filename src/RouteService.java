import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RouteService {
    private final List<Tour> tours = new ArrayList<>();

    public List<Tour> search(String text) {
        return tours.stream()
                .filter(t -> t.getName().toLowerCase().contains(text.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void add(Tour tour) { tours.add(tour); }

    public List<Tour> getAll() { return new ArrayList<>(tours); }

    public List<Tour> filterBySeason(String season) {
        return tours.stream()
                .filter(t -> t.getSeason().equalsIgnoreCase(season))
                .collect(Collectors.toList());
    }
}
