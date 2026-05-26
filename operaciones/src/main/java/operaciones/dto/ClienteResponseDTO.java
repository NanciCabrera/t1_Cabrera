package operaciones.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ClienteResponseDTO {
    private Long idCliente;
    private String nomCliente;
    private BigDecimal lineaAsignada;
    private BigDecimal lineaDisponible;
}