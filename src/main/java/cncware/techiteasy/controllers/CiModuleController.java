package cncware.techiteasy.controllers;

import cncware.techiteasy.dtos.CiModuleInputDto;
import cncware.techiteasy.dtos.CiModuleOutputDto;
import cncware.techiteasy.services.CiModuleService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ci-modules")
public class CiModuleController {

    private final CiModuleService service;

    public CiModuleController(CiModuleService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CiModuleOutputDto>> getAllCiModules(){

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CiModuleOutputDto> getCiModuleById(@PathVariable long id){

        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<CiModuleOutputDto> createCiModule(@Valid @RequestBody CiModuleInputDto inputDto){

        return ResponseEntity.created(null).body(service.create(inputDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CiModuleOutputDto> updateCiModule(@PathVariable Long id,@Valid  @RequestBody CiModuleInputDto inputDto){

        return ResponseEntity.ok(service.update(id, inputDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCiModule(@PathVariable Long id){

        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
