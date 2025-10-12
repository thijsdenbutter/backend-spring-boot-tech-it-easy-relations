package cncware.techiteasy.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

public class RemoteController {

    @Id
    @GeneratedValue
    private long id;
    private String compatibleWith;
    private String batteryType;
    private String name;
    private String brand;
    private double price;
    private int originalStock;
}
