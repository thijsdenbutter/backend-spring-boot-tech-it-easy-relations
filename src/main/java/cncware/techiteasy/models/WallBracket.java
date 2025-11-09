package cncware.techiteasy.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "wall_brackets")
public class WallBracket {

    @Id
    @GeneratedValue
    private long id;
    private String size;
    private boolean adjustable;
    private String name;
    private double price;

    @ManyToMany(mappedBy = "wallBrackets")
    private List<Television> televisions;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public boolean isAdjustable() {
        return adjustable;
    }

    public void setAdjustable(boolean adjustable) {
        this.adjustable = adjustable;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<Television> getTelevisions() {
        return televisions;
    }

    public void setTelevisions(Television television) {
        if (televisions != null) televisions = new ArrayList<>();
        this.televisions.add(television);
    }
}
