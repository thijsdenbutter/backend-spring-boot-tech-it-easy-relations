package cncware.techiteasy.controllers;

import cncware.techiteasy.dto.TelevisionInputDto;
import cncware.techiteasy.dto.TelevisionOutputDto;
import cncware.techiteasy.exceptions.RecordNotFoundException;
import cncware.techiteasy.models.Television;
import cncware.techiteasy.repositories.TelevisionRepository;
import cncware.techiteasy.service.TelevisionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/televisions")
public class TelevisionController {

private final TelevisionRepository televisionRepository;
private final TelevisionService service;

    public TelevisionController(TelevisionRepository televisionRepository, TelevisionService service) {
        this.televisionRepository = televisionRepository;
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<TelevisionOutputDto>> getTelevisions(){

        return ResponseEntity.ok(service.getAllTelevisions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Television> getTelevisions(@PathVariable Long id){

        Optional<Television> requestedTelevision = televisionRepository.findById(id);

        if (requestedTelevision.isPresent()){
            return ResponseEntity.ok(requestedTelevision.get());
        } else {
            throw new RecordNotFoundException("Id " + id + " is not found");
        }
    }

    @PostMapping
    public ResponseEntity<TelevisionOutputDto> createTelevision(@RequestBody TelevisionInputDto television){

        return ResponseEntity.created(null).body(service.createTelevision(television));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Television> changeTelevision(@PathVariable Long id, @RequestBody Television newTelevision){

        Optional<Television> televisionToUpdate = televisionRepository.findById(id);

        if(televisionToUpdate.isPresent()){
            Television television = televisionToUpdate.get();

            television.setType(newTelevision.getType());
            television.setBrand(newTelevision.getBrand());
            television.setName(newTelevision.getName());
            television.setPrice(newTelevision.getPrice());
            television.setAvailableSize(newTelevision.getAvailableSize());
            television.setRefreshRate(newTelevision.getRefreshRate());
            television.setScreenType(newTelevision.getScreenType());
            television.setScreenQuality(newTelevision.getScreenQuality());
            television.setSmartTv(newTelevision.isSmartTv());
            television.setWifi(newTelevision.isWifi());
            television.setVoiceControl(newTelevision.isVoiceControl());
            television.setHdr(newTelevision.isHdr());
            television.setBluetooth(newTelevision.isBluetooth());
            television.setAmbiLight(newTelevision.isAmbiLight());
            television.setOriginalStock(newTelevision.getOriginalStock());
            television.setSold(newTelevision.getSold());

            return ResponseEntity.ok(televisionRepository.save(television));
        } else {
            throw new RecordNotFoundException("Id " + id + " is not found");
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteTelevision(@PathVariable Long id){

        televisionRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
