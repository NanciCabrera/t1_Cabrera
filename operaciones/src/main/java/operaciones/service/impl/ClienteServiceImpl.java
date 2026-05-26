package operaciones.service.impl;


import operaciones.dto.ClienteRequestDTO;
import operaciones.dto.ClienteResponseDTO;
import operaciones.entity.Cliente;
import operaciones.mapper.ClienteMapper;
import operaciones.repository.ClienteRepository;
import operaciones.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {
    @Autowired private ClienteRepository repository;
    @Autowired private ClienteMapper mapper;

    @Override
    public ClienteResponseDTO registrar(ClienteRequestDTO requestDTO) {
        Cliente guardado = repository.save(mapper.toEntity(requestDTO));
        return mapper.toResponseDto(guardado);
    }

    @Override
    public List<ClienteResponseDTO> listarTodos() {
        return mapper.toResponseDtoList(repository.findAll());
    }

    @Override
    public ClienteResponseDTO obtenerPorId(Long id) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        return mapper.toResponseDto(cliente);
    }
}