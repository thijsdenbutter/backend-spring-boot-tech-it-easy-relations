package cncware.techiteasy.services;

import cncware.techiteasy.dtos.TelevisionInputDto;
import cncware.techiteasy.dtos.TelevisionOutputDto;
import cncware.techiteasy.exceptions.RecordNotFoundException;
import cncware.techiteasy.mappers.TelevisionMapper;
import cncware.techiteasy.models.Television;
import cncware.techiteasy.repositories.TelevisionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TelevisionService {

    private final TelevisionRepository repository;

    public TelevisionService(TelevisionRepository repository) {
        this.repository = repository;
    }

    public TelevisionOutputDto createTelevision (TelevisionInputDto televisionInputDto){

        Television television = TelevisionMapper.toEntity(televisionInputDto);
        repository.save(television);

        return TelevisionMapper.toOutputDto(television);
    }

    public List<TelevisionOutputDto> getAllTelevisions(){

        List<TelevisionOutputDto> televisions;
        televisions = TelevisionMapper.toOutputDtoList(repository.findAll());

        return televisions;
    }

    public TelevisionOutputDto getTelevision(Long id){

        return TelevisionMapper.toOutputDto(
                repository.findById(id)
                        .orElseThrow(()-> new RecordNotFoundException("Television with id " + id + " not found")));
    }

    public TelevisionOutputDto updateTelevision(Long id, TelevisionInputDto television){

        Television existingTelevision = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Television with id " + id + " not found"));

        Television newTelevision = TelevisionMapper.toEntity(television);

            existingTelevision.setType(newTelevision.getType());
            existingTelevision.setBrand(newTelevision.getBrand());
            existingTelevision.setName(newTelevision.getName());
            existingTelevision.setPrice(newTelevision.getPrice());
            existingTelevision.setAvailableSize(newTelevision.getAvailableSize());
            existingTelevision.setRefreshRate(newTelevision.getRefreshRate());
            existingTelevision.setScreenType(newTelevision.getScreenType());
            existingTelevision.setScreenQuality(newTelevision.getScreenQuality());
            existingTelevision.setSmartTv(newTelevision.isSmartTv());
            existingTelevision.setWifi(newTelevision.isWifi());
            existingTelevision.setVoiceControl(newTelevision.isVoiceControl());
            existingTelevision.setHdr(newTelevision.isHdr());
            existingTelevision.setBluetooth(newTelevision.isBluetooth());
            existingTelevision.setAmbiLight(newTelevision.isAmbiLight());
            existingTelevision.setOriginalStock(newTelevision.getOriginalStock());
            existingTelevision.setSold(newTelevision.getSold());

            Television savedTelevision = repository.save(existingTelevision);

            return TelevisionMapper.toOutputDto(savedTelevision);

    }

    public void deleteTelevision(Long id){

        Television television = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Television with id " + id + " not found"));

        repository.delete(television);
    }
}
