package cncware.techiteasy.services;

import cncware.techiteasy.dtos.RemoteControllerInputDto;
import cncware.techiteasy.dtos.RemoteControllerOutputDto;
import cncware.techiteasy.exceptions.RecordNotFoundException;
import cncware.techiteasy.mappers.RemoteControllerMapper;
import cncware.techiteasy.models.RemoteController;
import cncware.techiteasy.repositories.RemoteControllerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RemoteControllerService {

    private final RemoteControllerRepository repository;

    public RemoteControllerService(RemoteControllerRepository repository) {
        this.repository = repository;
    }

    public RemoteControllerOutputDto create(RemoteControllerInputDto inputDto) {
        RemoteController ciModule = RemoteControllerMapper.toEntity(inputDto);

        return RemoteControllerMapper.toOutputDto(repository.save(ciModule));
    }

    public List<RemoteControllerOutputDto> getAll() {

        return RemoteControllerMapper.toOutputDtoList(repository.findAll());
    }

    public RemoteControllerOutputDto getById(long id){
        RemoteController entity = repository.findById(id).orElseThrow(() ->
                new RecordNotFoundException("RemoteController with id " + id + " not found"));

        return RemoteControllerMapper.toOutputDto(entity);
    }

    public RemoteControllerOutputDto update(long id, RemoteControllerInputDto inputDto) {
        RemoteController existingEntity = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("RemoteController with id " + id + " not found"));

        RemoteControllerMapper.updateEntity(existingEntity, inputDto);

        return RemoteControllerMapper.toOutputDto(repository.save(existingEntity));
    }

    public void delete(long id){
        RemoteController entity = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("RemoteController with id " + id + " not found"));

        repository.delete(entity);
    }
}
