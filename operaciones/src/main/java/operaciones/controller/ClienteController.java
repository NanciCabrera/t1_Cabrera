package operaciones.controller;


import operaciones.dto.ClienteRequestDTO;
import operaciones.dto.ClienteResponseDTO;
import operaciones.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/operaciones/clientes")
public class ClienteController {
    @Autowired private ClienteService service;

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> registrar(@RequestBody ClienteRequestDTO requestDTO) {
        return new ResponseEntity<>(service.registrar(requestDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.obtenerPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}