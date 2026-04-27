public class Client extends Person {
    private String complaint;
    private int carId;

    public Client(String fullName, String phoneNumber, String complaint, int carId) {
        super(fullName, phoneNumber);
        this.complaint = complaint;
        this.carId = carId;
    }

    @Override
    public String getInfo() {
        return "Клієнт: " + fullName + ", Авто ID: " + carId;
    }

    public String getComplaint() { return complaint; }
    public int getCarId() { return carId; }
}
