package cncware.techiteasy.service;

import cncware.techiteasy.dto.TelevisionInputDto;
import cncware.techiteasy.dto.TelevisionOutputDto;
import cncware.techiteasy.mapper.TelevisionMapper;
import cncware.techiteasy.models.Television;
import cncware.techiteasy.repositories.TelevisionRepository;
import org.springframework.http.ResponseEntity;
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
}
