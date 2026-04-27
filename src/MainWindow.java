import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {
    private ServiceStationManager manager;
    private DataManager dataManager = new DataManager(); // Додано після рефакторингу
    private JTable masterTable, clientTable, carTable;

    public MainWindow(ServiceStationManager manager) {
        this.manager = manager;
        setTitle("Система управління " + Person.stationName);
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JToolBar toolBar = new JToolBar();
        JButton addMasterBtn = new JButton("➕ Додати Майстра");
        addMasterBtn.addActionListener(e -> handleAddMaster());
        JButton addClientBtn = new JButton("➕ Додати Клієнта");
        addClientBtn.addActionListener(e -> handleAddClient());
        JButton addCarBtn = new JButton("➕ Додати Авто");
        addCarBtn.addActionListener(e -> handleAddCar());

        toolBar.add(addMasterBtn);
        toolBar.add(addClientBtn);
        toolBar.add(addCarBtn);
        add(toolBar, BorderLayout.NORTH);

        setJMenuBar(createMenuBar());

        JTabbedPane tabbedPane = new JTabbedPane();
        masterTable = createTable(new String[]{"ПІБ", "Телефон", "Адреса", "Спеціалізація"});
        tabbedPane.addTab("Майстри", new JScrollPane(masterTable));
        clientTable = createTable(new String[]{"ПІБ", "Телефон", "Скарга", "ID Авто"});
        tabbedPane.addTab("Клієнти", new JScrollPane(clientTable));
        carTable = createTable(new String[]{"ID", "Марка", "Рік", "Вартість", "Термін (дні)"});
        tabbedPane.addTab("Автомобілі", new JScrollPane(carTable));
        add(tabbedPane, BorderLayout.CENTER);

        JButton refreshBtn = new JButton("Оновити таблиці");
        refreshBtn.addActionListener(e -> refreshAllTables());
        JPanel bp = new JPanel(); bp.add(refreshBtn);
        add(bp, BorderLayout.SOUTH);

        dataManager.loadData(manager); // Виправлено виклик
        refreshAllTables();
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Файл");
        JMenuItem saveItem = new JMenuItem("Зберегти");
        JMenuItem loadItem = new JMenuItem("Завантажити");

        // Виправлені виклики через dataManager
        saveItem.addActionListener(e -> { dataManager.saveData(manager); JOptionPane.showMessageDialog(this, "Збережено!"); });
        loadItem.addActionListener(e -> { dataManager.loadData(manager); refreshAllTables(); JOptionPane.showMessageDialog(this, "Завантажено!"); });

        fileMenu.add(saveItem); fileMenu.add(loadItem);
        menuBar.add(fileMenu);

        JMenu queryMenu = new JMenu("Запити");
        addQueryMenuItem(queryMenu, "Кількість клієнтів", () -> "Всього: " + manager.getTotalClients());
        addQueryMenuItem(queryMenu, "Середній термін", () -> String.format("%.1f днів", manager.calculateAverageRepairDuration()));
        addQueryMenuItem(queryMenu, "Топ скарга", () -> manager.getMostCommonComplaint());
        menuBar.add(queryMenu);

        return menuBar;
    }

    // Решта методів (handleAdd..., refreshAllTables, fillTable) залишаються як у тебе
    private void handleAddMaster() {
        String name = JOptionPane.showInputDialog(this, "Введіть ПІБ:");
        if (name == null || name.trim().isEmpty()) return;
        manager.addMaster(new Master(name, "000", "Адреса", "Спеціалізація"));
        refreshAllTables();
    }

    private void handleAddClient() {
        String name = JOptionPane.showInputDialog(this, "Введіть ПІБ:");
        if (name == null || name.trim().isEmpty()) return;
        manager.addClient(new Client(name, "000", "Скарга", 0));
        refreshAllTables();
    }

    private void handleAddCar() {
        String idStr = JOptionPane.showInputDialog(this, "ID:");
        if (idStr == null) return;
        manager.addCar(new Car(Integer.parseInt(idStr), "Марка", 2020, 1000, 2));
        refreshAllTables();
    }

    private void addQueryMenuItem(JMenu menu, String title, java.util.function.Supplier<String> action) {
        JMenuItem item = new JMenuItem(title);
        item.addActionListener(e -> JOptionPane.showMessageDialog(this, action.get()));
        menu.add(item);
    }

    private JTable createTable(String[] cols) { return new JTable(new DefaultTableModel(cols, 0)); }

    public void refreshAllTables() {
        fillTable(masterTable, manager.getMastersList(), m -> new Object[]{m.getFullName(), m.getPhoneNumber(), m.getAddress(), m.getSpecialization()});
        fillTable(clientTable, manager.getClientList(), c -> new Object[]{c.getFullName(), c.getPhoneNumber(), c.getComplaint(), c.getCarId()});
        fillTable(carTable, manager.getCarList(), c -> new Object[]{c.getId(), c.getBrand(), c.getYear(), c.getCost(), c.getRepairDuration()});
    }

    private <T> void fillTable(JTable t, List<T> l, java.util.function.Function<T, Object[]> m) {
        DefaultTableModel model = (DefaultTableModel) t.getModel();
        model.setRowCount(0);
        for (T item : l) model.addRow(m.apply(item));
    }
}