import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RouteService {
    private final List<Tour> tours = new ArrayList<>();

    public void add(Tour tour) { tours.add(tour); }

    public List<Tour> getAll() { return new ArrayList<>(tours); }
}
