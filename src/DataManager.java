import java.io.*;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class DataManager {

    public void saveData(ServiceStationManager manager) {
        try {
            saveToFile("masters.txt", manager.getMastersList(), m -> m.getFullName() + ";" + m.getPhoneNumber() + ";" + m.getAddress() + ";" + m.getSpecialization());
            saveToFile("clients.txt", manager.getClientList(), c -> c.getFullName() + ";" + c.getPhoneNumber() + ";" + c.getComplaint() + ";" + c.getCarId());
            saveToFile("cars.txt", manager.getCarList(), car -> car.getId() + ";" + car.getBrand() + ";" + car.getYear() + ";" + car.getCost() + ";" + car.getRepairDuration());
        } catch (IOException e) {
            System.err.println("Помилка збереження: " + e.getMessage());
        }
    }

    public void loadData(ServiceStationManager manager) {
        manager.getMastersList().clear();
        manager.getClientList().clear();
        manager.getCarList().clear();
        try {
            loadFromFile("masters.txt", p -> manager.addMaster(new Master(p[0], p[1], p[2], p[3])));
            loadFromFile("clients.txt", p -> manager.addClient(new Client(p[0], p[1], p[2], Integer.parseInt(p[3]))));
            loadFromFile("cars.txt", p -> manager.addCar(new Car(Integer.parseInt(p[0]), p[1], Integer.parseInt(p[2]), Double.parseDouble(p[3]), Integer.parseInt(p[4]))));
        } catch (IOException | NumberFormatException e) {
            System.out.println("Файли порожні або відсутні.");
        }
    }

    private <T> void saveToFile(String filename, List<T> list, Function<T, String> mapper) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (T item : list) {
                writer.write(mapper.apply(item));
                writer.newLine();
            }
        }
    }

    private void loadFromFile(String filename, Consumer<String[]> parser) throws IOException {
        File file = new File(filename);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) parser.accept(line.split(";"));
            }
        }
    }
}