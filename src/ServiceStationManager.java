import java.util.*;
import java.util.stream.Collectors;

public class ServiceStationManager {
    private List<Master> masterList = new ArrayList<>();
    private List<Client> clientList = new ArrayList<>();
    private List<Car> carList = new ArrayList<>();

    public void addMaster(Master m) { masterList.add(m); }
    public void addClient(Client c) { clientList.add(c); }
    public void addCar(Car c) { carList.add(c); }

    public List<Master> getMastersList() { return masterList; }
    public List<Client> getClientList() { return clientList; }
    public List<Car> getCarList() { return carList; }

    // --- БІЗНЕС-ЛОГІКА (ЗАПИТИ) ---

    public int getTotalClients() {
        return clientList.size();
    }

    public List<Client> findClientsByComplaint(String search) {
        return clientList.stream()
                .filter(c -> c.getComplaint().toLowerCase().contains(search.toLowerCase()))
                .collect(Collectors.toList());
    }

    public double calculateAverageRepairDuration() {
        return carList.stream()
                .mapToInt(Car::getRepairDuration)
                .average()
                .orElse(0.0);
    }

    public List<Client> findClientsByCarBrand(String brand) {
        Set<Integer> carIds = carList.stream()
                .filter(car -> car.getBrand().equalsIgnoreCase(brand))
                .map(Car::getId)
                .collect(Collectors.toSet());

        return clientList.stream()
                .filter(c -> carIds.contains(c.getCarId()))
                .collect(Collectors.toList());
    }

    public String getMostCommonComplaint() {
        if (clientList.isEmpty()) return "Немає даних";

        // Використовуємо окремий приватний метод (Extract Method)
        Map<String, Integer> counts = getComplaintCounts();

        return counts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> e.getKey() + " (" + e.getValue() + " шт.)")
                .orElse("Немає даних");
    }

    private Map<String, Integer> getComplaintCounts() {
        Map<String, Integer> counts = new HashMap<>();
        for (Client c : clientList) {
            counts.put(c.getComplaint(), counts.getOrDefault(c.getComplaint(), 0) + 1);
        }
        return counts;
    }
}