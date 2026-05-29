package creditos.service.impl;

import creditos.client.OperacionesClient;
import creditos.dto.ClienteResponseDTO;
import creditos.dto.SolicitudRequestDTO;
import creditos.dto.SolicitudResponseDTO;
import creditos.entity.SolicitudCredito;
import creditos.mapper.SolicitudMapper;
import creditos.repository.SolicitudRepository;
import creditos.service.SolicitudService;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class SolicitudServiceImpl implements SolicitudService {

    @Autowired private SolicitudRepository repository;
    @Autowired private OperacionesClient operacionesClient;
    @Autowired private SolicitudMapper mapper;

    @Override
    public SolicitudResponseDTO registrarSolicitud(SolicitudRequestDTO requestDTO) {
        try {
            // 1. Validar existencia del cliente vía OpenFeign
            ClienteResponseDTO cliente = operacionesClient.obtenerClientePorId(requestDTO.getIdCliente());

            // 2. Mapear request a entidad
            SolicitudCredito solicitud = mapper.toEntity(requestDTO);

            // 3. Reglas de negocio: Asignar línea disponible y fecha actual
            solicitud.setLineaDisponible(cliente.getLineaDisponible());
            solicitud.setFechaSolicitud(LocalDate.now());

            // 4. Guardar y retornar
            SolicitudCredito guardada = repository.save(solicitud);
            return mapper.toResponseDto(guardada);

        } catch (FeignException.NotFound e) {
            throw new RuntimeException("Error: El cliente con ID " + requestDTO.getIdCliente() + " no está registrado en Operaciones.");
        }
    }
}
