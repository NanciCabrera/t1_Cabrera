package operaciones.mapper;

import operaciones.dto.ClienteRequestDTO;
import operaciones.dto.ClienteResponseDTO;
import operaciones.entity.Cliente;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    Cliente toEntity(ClienteRequestDTO requestDTO);
    ClienteResponseDTO toResponseDto(Cliente cliente);
    List<ClienteResponseDTO> toResponseDtoList(List<Cliente> clientes);
}
