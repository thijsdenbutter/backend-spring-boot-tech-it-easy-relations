package cncware.techiteasy.controllers;

import cncware.techiteasy.dtos.WallBracketInputDto;
import cncware.techiteasy.dtos.WallBracketOutputDto;
import cncware.techiteasy.services.WallBracketService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wall-brackets")
public class WallBracketController {

    private final WallBracketService service;

    public WallBracketController(WallBracketService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<WallBracketOutputDto>> getAllWallBrackets(){

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WallBracketOutputDto> getWallBracketById(@PathVariable long id){

        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<WallBracketOutputDto> createWallBracket(@Valid @RequestBody WallBracketInputDto inputDto){

        return ResponseEntity.created(null).body(service.create(inputDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WallBracketOutputDto> updateWallBracket(@PathVariable Long id,@Valid  @RequestBody WallBracketInputDto inputDto){

        return ResponseEntity.ok(service.update(id, inputDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWallBracket(@PathVariable Long id){

        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
