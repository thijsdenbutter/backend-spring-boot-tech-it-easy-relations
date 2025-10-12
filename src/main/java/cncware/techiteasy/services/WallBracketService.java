package cncware.techiteasy.services;

import cncware.techiteasy.dtos.WallBracketInputDto;
import cncware.techiteasy.dtos.WallBracketOutputDto;
import cncware.techiteasy.exceptions.RecordNotFoundException;
import cncware.techiteasy.mappers.WallBracketMapper;
import cncware.techiteasy.models.WallBracket;
import cncware.techiteasy.repositories.WallBracketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WallBracketService {

    private final WallBracketRepository repository;

    public WallBracketService(WallBracketRepository repository) {
        this.repository = repository;
    }

    public WallBracketOutputDto create(WallBracketInputDto inputDto) {
        WallBracket ciModule = WallBracketMapper.toEntity(inputDto);

        return WallBracketMapper.toOutputDto(repository.save(ciModule));
    }

    public List<WallBracketOutputDto> getAll() {

        return WallBracketMapper.toOutputDtoList(repository.findAll());
    }

    public WallBracketOutputDto getById(long id){
        WallBracket entity = repository.findById(id).orElseThrow(() ->
                new RecordNotFoundException("WallBracket with id " + id + " not found"));

        return WallBracketMapper.toOutputDto(entity);
    }

    public WallBracketOutputDto update(long id, WallBracketInputDto inputDto) {
        WallBracket existingEntity = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("WallBracket with id " + id + " not found"));

        WallBracketMapper.updateEntity(existingEntity, inputDto);

        return WallBracketMapper.toOutputDto(repository.save(existingEntity));
    }

    public void delete(long id){
        WallBracket entity = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("WallBracket with id " + id + " not found"));

        repository.delete(entity);
    }
}
