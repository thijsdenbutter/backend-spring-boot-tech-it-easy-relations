package cncware.techiteasy.mappers;

import cncware.techiteasy.dtos.RemoteControllerInputDto;
import cncware.techiteasy.dtos.RemoteControllerOutputDto;
import cncware.techiteasy.models.RemoteController;

import java.util.ArrayList;
import java.util.List;

public class RemoteControllerMapper {

    public static RemoteController toEntity (RemoteControllerInputDto inputDto) {

        RemoteController entity = new RemoteController();

        entity.setCompatibleWith(inputDto.compatibleWith);
        entity.setBatteryType(inputDto.batteryType);
        entity.setName(inputDto.name);
        entity.setBrand(inputDto.brand);
        entity.setPrice(inputDto.price);
        entity.setOriginalStock(inputDto.originalStock);

        return entity;
    }

    public static RemoteControllerOutputDto toOutputDto (RemoteController entity) {

        RemoteControllerOutputDto outputDto = new RemoteControllerOutputDto();

        outputDto.compatibleWith = entity.getCompatibleWith();
        outputDto.batteryType = entity.getBatteryType();
        outputDto.name = entity.getName();
        outputDto.brand = entity.getBrand();
        outputDto.price = entity.getPrice();
        outputDto.originalStock = entity.getOriginalStock();

        return outputDto;
    }

    public static List<RemoteControllerOutputDto> ToOutputDtoList(List<RemoteController> entityList){
        List<RemoteControllerOutputDto> outputDtoList = new ArrayList<>();

        for(RemoteController entity : entityList){
            outputDtoList.add(toOutputDto(entity));
        }

        return outputDtoList;
    }

    public static void UpdateEntity (RemoteController entity, RemoteControllerInputDto inputDto){
        entity.setCompatibleWith(inputDto.compatibleWith);
        entity.setBatteryType(inputDto.batteryType);
        entity.setName(inputDto.name);
        entity.setBrand(inputDto.brand);
        entity.setPrice(inputDto.price);
        entity.setOriginalStock(inputDto.originalStock);
    }
}
