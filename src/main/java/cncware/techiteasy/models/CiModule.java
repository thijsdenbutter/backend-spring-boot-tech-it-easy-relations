package cncware.techiteasy.models;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "ci_modules")
public class CiModule {

     @Id
     @GeneratedValue
     private long id;
     private String name;
     private String type;
     private double price;

     @OneToMany(mappedBy = "ciModule")
     private List<Television> televisionList;

     public long getId() {
          return id;
     }

     public void setId(long id) {
          this.id = id;
     }

     public String getName() {
          return name;
     }

     public void setName(String name) {
          this.name = name;
     }

     public String getType() {
          return type;
     }

     public void setType(String type) {
          this.type = type;
     }

     public double getPrice() {
          return price;
     }

     public void setPrice(double price) {
          this.price = price;
     }
}
