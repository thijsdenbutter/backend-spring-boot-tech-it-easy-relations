package cncware.techiteasy.controllers;

import cncware.techiteasy.dtos.IdInputDto;
import cncware.techiteasy.dtos.TelevisionInputDto;
import cncware.techiteasy.dtos.TelevisionOutputDto;
import cncware.techiteasy.services.TelevisionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/televisions")
public class TelevisionController {

private final TelevisionService service;

    public TelevisionController(TelevisionService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<TelevisionOutputDto>> getTelevisions(){

        return ResponseEntity.ok(service.getAllTelevisions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TelevisionOutputDto> getTelevisions(@PathVariable Long id){

        return ResponseEntity.ok(service.getTelevision(id));
    }

    @PostMapping
    public ResponseEntity<TelevisionOutputDto> createTelevision(@Valid @RequestBody TelevisionInputDto television){

        return ResponseEntity.created(null).body(service.createTelevision(television));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TelevisionOutputDto> updateTelevision(@PathVariable Long id,@Valid  @RequestBody TelevisionInputDto television){

        return ResponseEntity.ok(service.updateTelevision(id, television));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTelevision(@PathVariable Long id){

        service.deleteTelevision(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/remote-controller")
    public ResponseEntity<TelevisionOutputDto> assignRemoteControllerToTelevision(@PathVariable long id, @RequestBody IdInputDto remoteControllerIdInput){

        return ResponseEntity.ok(service.assignRemoteControllerToTelevision(id, remoteControllerIdInput.id));
    }

    @PutMapping("/{id}/ci-module")
    public ResponseEntity<TelevisionOutputDto> assignCiModuleToTelevision(@PathVariable long id, @RequestBody IdInputDto ciModuleIdInput){

        return ResponseEntity.ok(service.assignCiModuleToTelevision(id, ciModuleIdInput.id));
    }

    @PutMapping("/{id}/wall-bracket")
    public ResponseEntity<TelevisionOutputDto> assignWallBracketToTelevision(@PathVariable long id, @RequestBody IdInputDto wallBracketIdInput){

        return ResponseEntity.ok(service.assignWallBracketToTelevision(id, wallBracketIdInput.id));
    }


}
