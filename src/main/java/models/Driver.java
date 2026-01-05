package models;

import enums.OrderStatus;
import interfaces.DriverOperations;

import java.time.LocalDateTime;

public class Driver extends BaseEntity implements DriverOperations {
    private String name;
    private String licenseNumber;
    private LocalDateTime licenseExpiry;
    private static int idCounter = 1;

    public Driver(String name, String licenseNumber, LocalDateTime licenseExpiry) {
        super("Driver", idCounter++);
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.licenseExpiry = licenseExpiry;
    }
    public boolean isLicenseValid(){
        return LocalDateTime.now().isBefore(licenseExpiry);
    }

    @Override
    public void checkoutDelivery(Order order, String licenseNumber) {
        if (!this.licenseNumber.equals(licenseNumber))
        {
            throw new IllegalArgumentException("Invalid license number");
        }

        if(!isLicenseValid())
        {
            throw new IllegalStateException("Driver license expired");
        }

        order.setStatus((OrderStatus.IN_TRANSIT));
        System.out.println("Driver "+name+ " checked out order #" +order.getQueueNumber());
        System.out.println("License verified: "+licenseNumber);
    }
    public String getName() { return name; }
    public String getLicenseNumber() { return licenseNumber; }
}