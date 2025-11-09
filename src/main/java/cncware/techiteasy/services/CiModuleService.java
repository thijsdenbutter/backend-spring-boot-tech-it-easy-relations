package cncware.techiteasy.services;

import cncware.techiteasy.dtos.CiModuleInputDto;
import cncware.techiteasy.dtos.CiModuleOutputDto;
import cncware.techiteasy.exceptions.RecordNotFoundException;
import cncware.techiteasy.mappers.CiModuleMapper;
import cncware.techiteasy.models.CiModule;
import cncware.techiteasy.repositories.CiModuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CiModuleService {

    private final CiModuleRepository repository;

    public CiModuleService(CiModuleRepository repository) {
        this.repository = repository;
    }

    public CiModuleOutputDto create(CiModuleInputDto inputDto) {
        CiModule ciModule = CiModuleMapper.toEntity(inputDto);

        return CiModuleMapper.toOutputDto(repository.save(ciModule));
    }

    public List<CiModuleOutputDto> getAll() {

        return CiModuleMapper.toOutputDtoList(repository.findAll());
    }

    public CiModuleOutputDto getById(long id){
        CiModule entity = repository.findById(id).orElseThrow(() ->
                new RecordNotFoundException("CiModule with id " + id + " not found"));

        return CiModuleMapper.toOutputDto(entity);
    }

    public CiModuleOutputDto update(long id, CiModuleInputDto inputDto) {
        CiModule existingEntity = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("CiModule with id " + id + " not found"));

        CiModuleMapper.updateEntity(existingEntity, inputDto);

        return CiModuleMapper.toOutputDto(repository.save(existingEntity));
    }

    public void delete(long id){
        CiModule entity = repository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("CiModule with id " + id + " not found"));

        repository.delete(entity);
    }
}
