package creditos.controller;

import creditos.dto.SolicitudRequestDTO;
import creditos.dto.SolicitudResponseDTO;
import creditos.service.SolicitudService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/creditos/solicitudes")
public class SolicitudController {
    @Autowired private SolicitudService service;

    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody SolicitudRequestDTO requestDTO) {
        try {
            SolicitudResponseDTO response = service.registrarSolicitud(requestDTO);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
