package creditos.mapper;


import creditos.dto.SolicitudRequestDTO;
import creditos.dto.SolicitudResponseDTO;
import creditos.entity.SolicitudCredito;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SolicitudMapper {
    SolicitudCredito toEntity(SolicitudRequestDTO requestDTO);
    SolicitudResponseDTO toResponseDto(SolicitudCredito entity);
}
