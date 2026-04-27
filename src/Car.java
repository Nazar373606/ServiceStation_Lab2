public class Car {
    private int id;
    private String brand;
    private int year;
    private double cost;
    private int repairDuration; // У днях

    public Car(int id, String brand, int year, double cost, int repairDuration) {
        this.id = id;
        this.brand = brand;
        this.year = year;
        this.cost = cost;
        this.repairDuration = repairDuration;
    }

    public String getDetails() {
        return brand + " (" + year + ")";
    }

    public int getId() { return id; }
    public String getBrand() { return brand; }
    public int getYear() { return year; }
    public double getCost() { return cost; }
    public int getRepairDuration() { return repairDuration; }
}
