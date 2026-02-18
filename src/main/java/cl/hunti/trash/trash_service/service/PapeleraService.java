package cl.hunti.trash.trash_service.service;
import cl.hunti.trash.trash_service.dto.EnviarPapeleraRequest;
import cl.hunti.trash.trash_service.dto.PapeleraResponse;
import cl.hunti.trash.trash_service.dto.StatusResponse;
import cl.hunti.trash.trash_service.entity.HistorialPapeleraEntity;
import cl.hunti.trash.trash_service.entity.PapeleraEntity;
import cl.hunti.trash.trash_service.repository.HistorialPapeleraRepository;
import cl.hunti.trash.trash_service.repository.PapeleraRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PapeleraService {

    private final PapeleraRepository papeleraRepository;

    private final HistorialPapeleraRepository historialPapeleraRepository;

    public PapeleraService(PapeleraRepository papeleraRepository, HistorialPapeleraRepository historialPapeleraRepository) {
        this.papeleraRepository = papeleraRepository;
        this.historialPapeleraRepository = historialPapeleraRepository;
    }

    // Envia un recurso a la papelera creando el registro y guardando el historial
    public StatusResponse enviarAPapelera(EnviarPapeleraRequest req) {
        try {
            StatusResponse response = new StatusResponse();
            LocalDateTime ahora = LocalDateTime.now();
            LocalDateTime expira = ahora.plusDays(req.getDiasRetencion() != null ? req.getDiasRetencion() : 30);

            PapeleraEntity p = new PapeleraEntity();
            p.setId(UUID.randomUUID());
            p.setRecursoId(req.getRecursoId());
            p.setTipo(req.getTipo());
            p.setNombre(req.getNombre());
            p.setRuta(req.getRuta());
            p.setUsuarioId(req.getUsuarioId());
            p.setTenantId(req.getTenantId());
            p.setEliminadoEn(ahora);
            p.setExpiraEn(expira);
            p.setEstado("ELIMINADO");
            papeleraRepository.save(p);
            registrarLog(p.getId(), "ELIMINADO", req.getUsuarioId());
            response.setStatus("OK");
            return response;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Registra una accion realizada sobre un elemento de la papelera
    private void registrarLog(UUID papeleraId, String accion, String usuarioId) {
        HistorialPapeleraEntity historialPapelera = new HistorialPapeleraEntity();
        historialPapelera.setId(UUID.randomUUID());
        historialPapelera.setPapeleraId(papeleraId);
        historialPapelera.setAccion(accion);
        historialPapelera.setUsuarioId(usuarioId);
        historialPapelera.setFecha(LocalDateTime.now());
        historialPapeleraRepository.save(historialPapelera);
    }

    // Obtiene la lista de elementos en papelera segun filtros
    public List<PapeleraResponse> listar(String usuarioId, String tipo, String tenantId) {

        List<PapeleraEntity> lista;

        if (tipo != null && tenantId != null) {
            lista = papeleraRepository.findByUsuarioIdAndTipoAndTenantId(usuarioId, tipo, tenantId);
        } else if (tipo != null) {
            lista = papeleraRepository.findByUsuarioIdAndTipo(usuarioId, tipo);
        } else {
            lista = papeleraRepository.findByUsuarioId(usuarioId);
        }

        return lista.stream().map(this::map).toList();
    }

    // Busca un elemento especifico por su id
    public PapeleraResponse buscarPorId(UUID id) {
        PapeleraEntity p = papeleraRepository.findById(id).orElseThrow(() -> new RuntimeException("Elemento no encontrado"));
        return map(p);
    }

    // Convierte una entidad de papelera a su respuesta DTO
    private PapeleraResponse map(PapeleraEntity p) {
        return new PapeleraResponse(
                p.getId(),
                p.getRecursoId(),
                p.getTipo(),
                p.getNombre(),
                p.getRuta(),
                p.getUsuarioId(),
                p.getTenantId(),
                p.getEliminadoEn(),
                p.getExpiraEn(),
                p.getEstado()
        );
    }

    // Restaura un recurso desde la papelera segun una politica
    public PapeleraResponse restaurar(UUID id, String politica) {

        PapeleraEntity p = papeleraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe"));
        if ("FAIL".equals(politica) && !"ELIMINADO".equals(p.getEstado())) {
            throw new RuntimeException("Conflicto al restaurar");
        }
        p.setEstado("ACTIVO");
        PapeleraEntity guardado = papeleraRepository.save(p);
        registrarLog(id, "RESTAURADO", p.getUsuarioId());
        return map(guardado);
    }

    // Elimina un recurso de forma permanente
    public StatusResponse eliminarDefinitivo(UUID id) {
        papeleraRepository.deleteById(id);
        try {
            StatusResponse response = new StatusResponse();
            papeleraRepository.deleteById(id);
            response.setStatus("OK");
            return response;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Restaura multiples recursos en una sola operacion
    public void restaurarBulk(List<UUID> ids) {
        ids.forEach(id -> restaurar(id, "RENAME"));
    }

    // Elimina multiples recursos de forma permanente
    public StatusResponse eliminarBulk(List<UUID> ids) {
        try{
            StatusResponse response = new StatusResponse();
            ids.forEach(this::eliminarDefinitivo);
            response.setStatus("OK");
            return response;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Elimina todos los recursos que ya estan expirados
    public StatusResponse eliminarExpirados() {
        try{
            StatusResponse response = new StatusResponse();
            List<PapeleraEntity> expirados = papeleraRepository.findByExpiraEnBefore(LocalDateTime.now());
            expirados.forEach(p -> eliminarDefinitivo(p.getId()));
            response.setStatus("OK");
            return response;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Obtiene la cantidad de recursos agrupados por tipo para un tenant
    public Map<String, Long> metricasPorTipo(String tenantId) {
        List<Object[]> data = papeleraRepository.contarPorTipo(tenantId);
        return data.stream().collect(Collectors.toMap(
                r -> (String) r[0],
                r -> (Long) r[1]
        ));
    }
}
