package cncware.techiteasy.controllers;

import cncware.techiteasy.dtos.RemoteControllerInputDto;
import cncware.techiteasy.dtos.RemoteControllerOutputDto;
import cncware.techiteasy.services.RemoteControllerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/remote-controllers")
public class RemoteControllerController {

    private final RemoteControllerService service;

    public RemoteControllerController(RemoteControllerService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<RemoteControllerOutputDto>> getAllRemoteControllers(){

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RemoteControllerOutputDto> getRemoteControllerById(@PathVariable long id){

        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<RemoteControllerOutputDto> createRemoteController(@Valid @RequestBody RemoteControllerInputDto inputDto){

        return ResponseEntity.created(null).body(service.create(inputDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RemoteControllerOutputDto> updateRemoteController(@PathVariable Long id,@Valid  @RequestBody RemoteControllerInputDto inputDto){

        return ResponseEntity.ok(service.update(id, inputDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRemoteController(@PathVariable Long id){

        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
