package creditos.service;


import creditos.dto.SolicitudRequestDTO;
import creditos.dto.SolicitudResponseDTO;

public interface SolicitudService {
    SolicitudResponseDTO registrarSolicitud(SolicitudRequestDTO requestDTO);
}