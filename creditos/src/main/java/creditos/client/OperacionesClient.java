package creditos.client;


import creditos.dto.ClienteResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "operaciones-service", url = "http://localhost:8081/api/v1/operaciones/clientes")
public interface OperacionesClient {
    @GetMapping("/{id}")
    ClienteResponseDTO obtenerClientePorId(@PathVariable("id") Long id);
}