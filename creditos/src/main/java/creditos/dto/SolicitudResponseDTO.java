package creditos.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class SolicitudResponseDTO {
    private Long idSolicitud;
    private Long idCliente;
    private BigDecimal lineaDisponible;
    private BigDecimal montoCredito;
    private LocalDate fechaSolicitud;
}