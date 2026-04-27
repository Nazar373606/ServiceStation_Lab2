public class Master extends Person {
    private String address;
    private String specialization;

    public Master(String fullName, String phoneNumber, String address, String specialization) {
        super(fullName, phoneNumber);
        this.address = address;
        this.specialization = specialization;
    }

    @Override
    public String getInfo() {
        return "Майстер: " + fullName + " (" + specialization + ")";
    }

    public String getAddress() { return address; }
    public String getSpecialization() { return specialization; }
}
