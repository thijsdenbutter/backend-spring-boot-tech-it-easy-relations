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

    public TelevisionOutputDto updateTelevision(Long id, TelevisionInputDto inputDto){

        Television existingTelevision = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Television with id " + id + " not found"));

        TelevisionMapper.updateEntity(existingTelevision, inputDto);

            Television savedTelevision = repository.save(existingTelevision);

            return TelevisionMapper.toOutputDto(savedTelevision);

    }

    public void deleteTelevision(Long id){

        Television television = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Television with id " + id + " not found"));

        repository.delete(television);
    }
}
