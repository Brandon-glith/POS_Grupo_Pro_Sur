package com.grupoprosur.pointofsale.demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.grupoprosur.pointofsale.demo.ApplicationLayer.ServiceInterface;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.InputResponseDTO;
import com.grupoprosur.pointofsale.demo.InterfaceAdaptersMappers.Dtos.Request.InputRequestDTO;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/admin/inputs")
public class InputController {

    @Autowired
    private ServiceInterface<InputRequestDTO, InputResponseDTO> inputService;

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody InputRequestDTO dto) {
        try {
            return ResponseEntity.ok(inputService.save(dto));
        } catch (RuntimeException e) {
            // Aquí atrapamos las validaciones de "Nombre duplicado" o "Precio < 0"
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/list")
    public ResponseEntity<List<InputResponseDTO>> list() {
        return ResponseEntity.ok(inputService.findAllActive());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        inputService.delete(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<InputResponseDTO> update(@PathVariable Long id, @RequestBody InputRequestDTO dto) {
        return ResponseEntity.ok(inputService.update(id, dto));
    }

}
