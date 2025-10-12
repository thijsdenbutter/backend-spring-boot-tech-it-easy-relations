package cncware.techiteasy.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class RemoteControllerInputDto {

    @NotBlank
    public String compatibleWith;

    @NotBlank
    public String batteryType;

    @NotBlank
    public String name;

    @NotBlank
    public String brand;

    @Positive
    public double price;

    @Min(0)
    public int originalStock;

}
