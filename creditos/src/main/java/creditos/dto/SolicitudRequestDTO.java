package creditos.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class SolicitudRequestDTO {
    private Long idCliente;
    private BigDecimal montoCredito;
}