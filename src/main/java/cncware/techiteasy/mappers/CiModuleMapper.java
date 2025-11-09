package cncware.techiteasy.mappers;

import cncware.techiteasy.dtos.CiModuleInputDto;
import cncware.techiteasy.dtos.CiModuleOutputDto;
import cncware.techiteasy.models.CiModule;

import java.util.*;

public class CiModuleMapper {

    public static CiModule toEntity (CiModuleInputDto inputDto) {

        CiModule entity = new CiModule();

        entity.setName(inputDto.name);
        entity.setType(inputDto.type);
        entity.setPrice(inputDto.price);

        return entity;
    }

    public static CiModuleOutputDto toOutputDto (CiModule entity) {

        CiModuleOutputDto outputDto = new CiModuleOutputDto();

        outputDto.name = entity.getName();
        outputDto.type = entity.getType();
        outputDto.price = entity.getPrice();

        return outputDto;
    }

    public static List<CiModuleOutputDto> toOutputDtoList(List<CiModule> entityList){
        List<CiModuleOutputDto> outputDtoList = new ArrayList<>();

        for(CiModule entity : entityList){
            outputDtoList.add(toOutputDto(entity));
        }

        return outputDtoList;
    }

    public static void updateEntity (CiModule entity, CiModuleInputDto inputDto){
        entity.setName(inputDto.name);
        entity.setType(inputDto.type);
        entity.setPrice(inputDto.price);
    }
}
