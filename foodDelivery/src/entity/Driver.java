package entity;

import java.util.List;

public class Driver {
    String id;
    String name;
    DriverStatus driverStatus;

    public Driver(String id, String name, DriverStatus driverStatus) {
        this.id = id;
        this.name = name;
        this.driverStatus = driverStatus;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DriverStatus getDriverStatus() {
        return driverStatus;
    }

    public void setDriverStatus(DriverStatus driverStatus) {
        this.driverStatus = driverStatus;
    }
}
