package cncware.techiteasy.mappers;

import cncware.techiteasy.dtos.TelevisionInputDto;
import cncware.techiteasy.dtos.TelevisionOutputDto;
import cncware.techiteasy.models.Television;

import java.util.ArrayList;
import java.util.List;

public class TelevisionMapper {

    public static Television toEntity(TelevisionInputDto televisionRequestDto) {
        Television television = new Television();

        television.setType(televisionRequestDto.type);
        television.setBrand(televisionRequestDto.brand);
        television.setName(televisionRequestDto.name);
        television.setPrice(televisionRequestDto.price);
        television.setAvailableSize(televisionRequestDto.availableSize);
        television.setRefreshRate(televisionRequestDto.refreshRate);
        television.setScreenType(televisionRequestDto.screenType);
        television.setScreenQuality(televisionRequestDto.screenQuality);
        television.setSmartTv(televisionRequestDto.smartTv);
        television.setWifi(televisionRequestDto.wifi);
        television.setVoiceControl(televisionRequestDto.voiceControl);
        television.setHdr(televisionRequestDto.hdr);
        television.setBluetooth(televisionRequestDto.bluetooth);
        television.setAmbiLight(televisionRequestDto.ambiLight);
        television.setOriginalStock(televisionRequestDto.originalStock);
        television.setSold(televisionRequestDto.sold);

        return television;
    }

    public static TelevisionOutputDto toOutputDto(Television television) {
        TelevisionOutputDto dto = new TelevisionOutputDto();

        dto.id = television.getId();
        dto.type = television.getType();
        dto.brand = television.getBrand();
        dto.name = television.getName();
        dto.price = television.getPrice();
        dto.availableSize = television.getAvailableSize();
        dto.refreshRate = television.getRefreshRate();
        dto.screenType = television.getScreenType();
        dto.screenQuality = television.getScreenQuality();
        dto.smartTv = television.isSmartTv();
        dto.wifi = television.isWifi();
        dto.voiceControl = television.isVoiceControl();
        dto.hdr = television.isHdr();
        dto.bluetooth = television.isBluetooth();
        dto.ambiLight = television.isAmbiLight();
        dto.originalStock = television.getOriginalStock();
        dto.sold = television.getSold();

        return dto;
    }

    public static List<TelevisionOutputDto> toOutputDtoList(List<Television> televisions) {
        List<TelevisionOutputDto> televisionOutputDtos = new ArrayList<>();
        for (Television television : televisions){
            televisionOutputDtos.add(toOutputDto(television));
        }

        return televisionOutputDtos;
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
