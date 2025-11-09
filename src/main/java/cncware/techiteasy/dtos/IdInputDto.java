package cncware.techiteasy.dtos;

import jakarta.validation.constraints.NotBlank;

public class IdInputDto {
    @NotBlank
    public long id;
}
