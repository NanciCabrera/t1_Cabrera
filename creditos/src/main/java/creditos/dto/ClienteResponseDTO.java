package creditos.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ClienteResponseDTO {
    private Long idCliente;
    private String nomCliente;
    private BigDecimal lineaDisponible;
}