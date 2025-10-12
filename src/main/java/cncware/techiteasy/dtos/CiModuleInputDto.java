package cncware.techiteasy.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.format.annotation.NumberFormat;

public class CiModuleInputDto {

    @NotBlank
    public String name;

    @NotBlank
    public String type;

    @Positive
    @NumberFormat
    public double price;

}
