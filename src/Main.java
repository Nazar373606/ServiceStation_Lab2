import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        ServiceStationManager manager = new ServiceStationManager();

        // --- Додаємо початкові дані (для демонстрації) ---

        // Автомобілі:
        manager.addCar(new Car(101, "Toyota", 2018, 5500.0, 3));
        manager.addCar(new Car(102, "Honda", 2020, 800.0, 1));
        manager.addCar(new Car(103, "Toyota", 2015, 1200.0, 5));

        // Майстри:
        manager.addMaster(new Master("Іваненко П.С.", "0991234567", "Одеса", "Моторист"));
        manager.addMaster(new Master("Петренко О.І.", "0679876543", "Київ", "Електрик"));

        // Клієнти:
        manager.addClient(new Client("Коваленко М.В.", "0501112233", "Заміна масла", 101));
        manager.addClient(new Client("Сидоренко А.А.", "0637778899", "Проблеми з гальмами", 102));
        manager.addClient(new Client("Василенко В.В.", "0950009988", "Заміна масла", 103)); // Клієнт зі скаргою, що повторюється

        // Запуск графічного інтерфейсу
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow(manager);
            window.setVisible(true);
        });
    }
}
