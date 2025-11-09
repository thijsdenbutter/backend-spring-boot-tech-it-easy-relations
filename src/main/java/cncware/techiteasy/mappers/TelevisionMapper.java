package cncware.techiteasy.mappers;

import cncware.techiteasy.dtos.TelevisionInputDto;
import cncware.techiteasy.dtos.TelevisionOutputDto;
import cncware.techiteasy.models.Television;

import java.util.ArrayList;
import java.util.List;

public class TelevisionMapper {

    public static Television toEntity(TelevisionInputDto inputDto) {
        Television entity = new Television();

        entity.setType(inputDto.type);
        entity.setBrand(inputDto.brand);
        entity.setName(inputDto.name);
        entity.setPrice(inputDto.price);
        entity.setAvailableSize(inputDto.availableSize);
        entity.setRefreshRate(inputDto.refreshRate);
        entity.setScreenType(inputDto.screenType);
        entity.setScreenQuality(inputDto.screenQuality);
        entity.setSmartTv(inputDto.smartTv);
        entity.setWifi(inputDto.wifi);
        entity.setVoiceControl(inputDto.voiceControl);
        entity.setHdr(inputDto.hdr);
        entity.setBluetooth(inputDto.bluetooth);
        entity.setAmbiLight(inputDto.ambiLight);
        entity.setOriginalStock(inputDto.originalStock);
        entity.setSold(inputDto.sold);

        return entity;
    }

    public static TelevisionOutputDto toOutputDto(Television entity) {
        TelevisionOutputDto outputDto = new TelevisionOutputDto();

        outputDto.id = entity.getId();
        outputDto.type = entity.getType();
        outputDto.brand = entity.getBrand();
        outputDto.name = entity.getName();
        outputDto.price = entity.getPrice();
        outputDto.availableSize = entity.getAvailableSize();
        outputDto.refreshRate = entity.getRefreshRate();
        outputDto.screenType = entity.getScreenType();
        outputDto.screenQuality = entity.getScreenQuality();
        outputDto.smartTv = entity.isSmartTv();

        outputDto.wifi = entity.isWifi();
        outputDto.voiceControl = entity.isVoiceControl();
        outputDto.hdr = entity.isHdr();
        outputDto.bluetooth = entity.isBluetooth();
        outputDto.ambiLight = entity.isAmbiLight();
        outputDto.originalStock = entity.getOriginalStock();
        outputDto.sold = entity.getSold();

        if (entity.getRemoteController() != null){
            outputDto.remoteController = RemoteControllerMapper.toOutputDto(entity.getRemoteController());
        }

        if (entity.getCiModule() != null){
            outputDto.ciModule = CiModuleMapper.toOutputDto(entity.getCiModule());
        }

        if (entity.getWallBrackets() != null){
            outputDto.wallBrackets = WallBracketMapper.toOutputDtoList(entity.getWallBrackets());
        }

        return outputDto;
    }

    public static List<TelevisionOutputDto> toOutputDtoList(List<Television> entities) {
        List<TelevisionOutputDto> outputDtos = new ArrayList<>();
        for (Television entity : entities){
            outputDtos.add(toOutputDto(entity));

        }

        return outputDtos;
    }

    public static void updateEntity(Television entity, TelevisionInputDto inputDto){
        entity.setType(inputDto.type);
        entity.setBrand(inputDto.brand);
        entity.setName(inputDto.name);
        entity.setPrice(inputDto.price);
        entity.setAvailableSize(inputDto.availableSize);
        entity.setRefreshRate(inputDto.refreshRate);
        entity.setScreenType(inputDto.screenType);
        entity.setScreenQuality(inputDto.screenQuality);
        entity.setSmartTv(inputDto.smartTv);
        entity.setWifi(inputDto.wifi);
        entity.setVoiceControl(inputDto.voiceControl);
        entity.setHdr(inputDto.hdr);
        entity.setBluetooth(inputDto.bluetooth);
        entity.setAmbiLight(inputDto.ambiLight);
        entity.setOriginalStock(inputDto.originalStock);
        entity.setSold(inputDto.sold);
    }

}
