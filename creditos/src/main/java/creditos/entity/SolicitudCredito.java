package creditos.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "solicitudes")
@Data
public class SolicitudCredito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSolicitud;
    private Long idCliente;
    private BigDecimal lineaDisponible;
    private BigDecimal montoCredito;
    private LocalDate fechaSolicitud;
}