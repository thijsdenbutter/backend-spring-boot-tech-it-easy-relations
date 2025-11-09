package cncware.techiteasy.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.format.annotation.NumberFormat;

public class TelevisionInputDto {

    @NotBlank
    public String type;

    @NotBlank
    public String brand;

    @NotBlank
    public String name;

    @Positive
    @NumberFormat
    public double price;

    @Positive
    public double availableSize;

    @Positive
    public int refreshRate;

    @NotBlank
    public String screenType;

    @NotBlank
    public String screenQuality;

    public boolean smartTv;
    public boolean wifi;
    public boolean voiceControl;
    public boolean hdr;
    public boolean bluetooth;
    public boolean ambiLight;

    @Min(0)
    public int originalStock;

    @Min(0)
    public int sold;

}
