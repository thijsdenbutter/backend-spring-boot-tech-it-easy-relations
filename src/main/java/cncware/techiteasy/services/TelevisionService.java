package cncware.techiteasy.services;

import cncware.techiteasy.dtos.TelevisionInputDto;
import cncware.techiteasy.dtos.TelevisionOutputDto;
import cncware.techiteasy.exceptions.RecordNotFoundException;
import cncware.techiteasy.mappers.TelevisionMapper;
import cncware.techiteasy.models.CiModule;
import cncware.techiteasy.models.RemoteController;
import cncware.techiteasy.models.Television;
import cncware.techiteasy.models.WallBracket;
import cncware.techiteasy.repositories.CiModuleRepository;
import cncware.techiteasy.repositories.RemoteControllerRepository;
import cncware.techiteasy.repositories.TelevisionRepository;
import cncware.techiteasy.repositories.WallBracketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TelevisionService {

    private final TelevisionRepository repository;
    private final RemoteControllerRepository remoteControllerRepository;
    private final CiModuleRepository ciModuleRepository;
    private final WallBracketRepository wallBracketRepository;

    public TelevisionService(TelevisionRepository repository, RemoteControllerRepository remoteControllerRepository, CiModuleRepository ciModuleRepository, WallBracketRepository wallBracketRepository) {
        this.repository = repository;
        this.remoteControllerRepository = remoteControllerRepository;
        this.ciModuleRepository = ciModuleRepository;
        this.wallBracketRepository = wallBracketRepository;
    }

    public TelevisionOutputDto createTelevision(TelevisionInputDto televisionInputDto){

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

    public TelevisionOutputDto assignRemoteControllerToTelevision (long idTelevision, long idRemoteController){
        Television television = repository.findById(idTelevision)
                .orElseThrow(() -> new RecordNotFoundException("Television with id " + idTelevision + " not found"));

        RemoteController remoteController = remoteControllerRepository.findById(idRemoteController)
                .orElseThrow(() -> new RecordNotFoundException("RemoteController with id " + idRemoteController + " not found"));

        television.setRemoteController(remoteController);

        repository.save(television);
        return TelevisionMapper.toOutputDto(television);
    }


    public TelevisionOutputDto assignCiModuleToTelevision (long idTelevision, long idCiModule){
        Television television = repository.findById(idTelevision)
                .orElseThrow(() -> new RecordNotFoundException("Television with id " + idTelevision + " not found"));

        CiModule ciModule = ciModuleRepository.findById(idCiModule)
                .orElseThrow(() -> new RecordNotFoundException("CiModule with id " + idCiModule + " not found"));

        television.setCiModule(ciModule);

        repository.save(television);
        return TelevisionMapper.toOutputDto(television);
    }

    public TelevisionOutputDto assignWallBracketToTelevision (long idTelevision, long idWallBracket){
        Television television = repository.findById(idTelevision)
                .orElseThrow(() -> new RecordNotFoundException("Television with id " + idTelevision + " not found"));

        WallBracket wallBracket = wallBracketRepository.findById(idWallBracket)
                .orElseThrow(() -> new RecordNotFoundException("Wallbracket with id " + idWallBracket + " not found"));

        television.setWallBrackets(wallBracket);

        repository.save(television);
        return TelevisionMapper.toOutputDto(television);
    }
}
