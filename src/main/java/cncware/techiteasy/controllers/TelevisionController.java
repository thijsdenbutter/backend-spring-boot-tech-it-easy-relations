package cncware.techiteasy.controllers;

import cncware.techiteasy.exceptions.RecordNotFoundException;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/televisions")
public class TelevisionController {

    @GetMapping
    public ResponseEntity<String> GetTelevisions(){
        return ResponseEntity.ok("all televisions");
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> GetTelevisions(@PathVariable int id){
        if (id == 1){
            return ResponseEntity.ok("your specific television");
        } else {
            throw new RecordNotFoundException("Id " + id + " is not found");
        }
    }

    @PostMapping
    public ResponseEntity<String> CreateTelevision(){
        return ResponseEntity.created(null).body("Television");
    }

    @PutMapping()
    public ResponseEntity<String> ChangeTelevision(@RequestParam int id){
        return ResponseEntity.ok("Updated television with id " + id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> DeleteTelevision(@PathVariable int id){
        return ResponseEntity.noContent().build();
    }
}
