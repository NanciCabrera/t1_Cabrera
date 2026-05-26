package operaciones.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ClienteRequestDTO {
    private String nomCliente;
    private BigDecimal lineaAsignada;
    private BigDecimal lineaDisponible;
}