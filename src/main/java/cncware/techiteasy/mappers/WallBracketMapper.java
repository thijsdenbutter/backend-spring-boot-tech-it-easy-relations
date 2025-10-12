package cncware.techiteasy.mappers;

import cncware.techiteasy.dtos.WallBracketInputDto;
import cncware.techiteasy.dtos.WallBracketOutputDto;
import cncware.techiteasy.models.WallBracket;

import java.util.ArrayList;
import java.util.List;

public class WallBracketMapper {

    public static WallBracket toEntity (WallBracketInputDto inputDto) {

        WallBracket entity = new WallBracket();

        entity.setSize(inputDto.size);
        entity.setAdjustable(inputDto.adjustable);
        entity.setName(inputDto.name);
        entity.setPrice(inputDto.price);

        return entity;
    }

    public static WallBracketOutputDto toOutputDto (WallBracket entity) {

        WallBracketOutputDto outputDto = new WallBracketOutputDto();

        outputDto.size = entity.getSize();
        outputDto.adjustable = entity.isAdjustable();
        outputDto.name = entity.getName();
        outputDto.price = entity.getPrice();

        return outputDto;
    }

    public static List<WallBracketOutputDto> ToOutputDtoList(List<WallBracket> entityList){
        List<WallBracketOutputDto> outputDtoList = new ArrayList<>();

        for(WallBracket entity : entityList){
            outputDtoList.add(toOutputDto(entity));
        }

        return outputDtoList;
    }

    public static void UpdateEntity (WallBracket entity, WallBracketInputDto inputDto){
        entity.setSize(inputDto.size);
        entity.setAdjustable(inputDto.adjustable);
        entity.setName(inputDto.name);
        entity.setPrice(inputDto.price);
    }
}
