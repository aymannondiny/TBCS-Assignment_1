package models;

public class Customer extends BaseEntity {
    private String name;
    private String contact;
    private boolean isRegistered;
    private int monthlyOrderCount;
    private static int idCounter = 1;
    public Customer(String name, String contact, boolean isRegistered) {
        super("CUST", idCounter);
        idCounter++;
        this.name = name;
        this.contact = contact;
        this.isRegistered = isRegistered;
        this.monthlyOrderCount = 0;
    }

    public void incrementMonthlyOrder() {
        this.monthlyOrderCount++;
    }

    public double calculateDiscount()
    {
        if (!isRegistered) return 0.0;
        if (monthlyOrderCount >= 10) return 0.15;
        if (monthlyOrderCount >= 5) return 0.10;
        if (monthlyOrderCount >= 3) return 0.05;
        return 0.0;
    }

    public String getName() { return name; }
    public String getContact() { return contact; }
    public boolean isRegistered() { return isRegistered; }
    public int getMonthlyOrderCount() { return monthlyOrderCount; }
}
