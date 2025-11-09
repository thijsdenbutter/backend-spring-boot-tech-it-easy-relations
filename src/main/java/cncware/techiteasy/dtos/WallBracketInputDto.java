package cncware.techiteasy.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class WallBracketInputDto {

    @NotBlank
    public String size;

    @NotNull
    public boolean adjustable;

    @NotBlank
    public String name;

    @Positive
    public double price;

}
