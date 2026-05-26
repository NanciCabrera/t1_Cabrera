package operaciones.service;


import operaciones.dto.ClienteRequestDTO;
import operaciones.dto.ClienteResponseDTO;

import java.util.List;

public interface ClienteService {
    ClienteResponseDTO registrar(ClienteRequestDTO requestDTO);
    List<ClienteResponseDTO> listarTodos();
    ClienteResponseDTO obtenerPorId(Long id);
}