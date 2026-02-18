package cl.hunti.trash.trash_service.controller;

import cl.hunti.trash.trash_service.dto.BulkRequest;
import cl.hunti.trash.trash_service.dto.EnviarPapeleraRequest;
import cl.hunti.trash.trash_service.dto.PapeleraResponse;
import cl.hunti.trash.trash_service.dto.StatusResponse;
import cl.hunti.trash.trash_service.service.PapeleraService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/papelera")
@Tag(name = "Papelera", description = "Gestion de recursos eliminados (Trash Service)")
public class PapeleraController {


    @Autowired
    private PapeleraService service;


    // Enviar a papelera
    @Operation(
            summary = "Enviar recurso a la papelera",
            description = "Mueve un recurso activo a la papelera y registra su eliminacion"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Recurso enviado a la papelera"),
            @ApiResponse(responseCode = "400", description = "Solicitud invalida"),
            @ApiResponse(responseCode = "401", description = "No autorizado")
    })
    @PostMapping
    public ResponseEntity<HttpStatusCode> enviar(@RequestBody EnviarPapeleraRequest req) {
        StatusResponse response = service.enviarAPapelera(req);
        return response.getStatus() != null
                ? ResponseEntity.ok().build()
                : ResponseEntity.badRequest().build();
    }

    // Listar papelera
    @Operation(
            summary = "Listar recursos en papelera",
            description = "Obtiene los recursos eliminados filtrados por usuario, tipo y tenant"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente"),
            @ApiResponse(responseCode = "400", description = "Parametros invalidos"),
            @ApiResponse(responseCode = "401", description = "No autorizado")
    })
    @GetMapping
    public List<PapeleraResponse> listar(
            @RequestParam String usuarioId,
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) String tenantId) {

        return service.listar(usuarioId, tipo, tenantId);
    }

    // Ver detalle
    @Operation(
            summary = "Obtener detalle de un recurso en papelera",
            description = "Obtiene toda la informacion de un recurso eliminado por su id"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Detalle obtenido"),
            @ApiResponse(responseCode = "404", description = "Recurso no encontrado"),
            @ApiResponse(responseCode = "401", description = "No autorizado")
    })
    @GetMapping("/detalles/{id}")
    public PapeleraResponse destalle(@PathVariable UUID id) {
        return service.buscarPorId(id);
    }

    // Restaurar recurso
    @Operation(
            summary = "Restaurar recurso",
            description = "Restaura un recurso eliminado segun la politica indicada"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Recurso restaurado"),
            @ApiResponse(responseCode = "400", description = "No se pudo restaurar"),
            @ApiResponse(responseCode = "404", description = "Recurso no encontrado")
    })
    @PostMapping("/{id}/restaurar")
    public ResponseEntity<PapeleraResponse> restaurar(
            @PathVariable UUID id,
            @RequestParam(defaultValue = "FAIL") String politica) {
        return ResponseEntity.ok(service.restaurar(id, politica));
    }

    // Eliminacion definitiva
    @Operation(
            summary = "Eliminar recurso definitivamente",
            description = "Elimina de forma permanente un recurso desde la papelera"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Recurso eliminado definitivamente"),
            @ApiResponse(responseCode = "400", description = "No se pudo eliminar"),
            @ApiResponse(responseCode = "404", description = "Recurso no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> eliminar(@PathVariable UUID id) {
        StatusResponse response = service.eliminarDefinitivo(id);
        return response.getStatus() != null
                ? ResponseEntity.ok().build()
                : ResponseEntity.badRequest().build();
    }

    // Restauracion masiva
    @Operation(
            summary = "Restaurar multiples recursos",
            description = "Restaura varios recursos desde la papelera usando una lista de ids"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Recursos restaurados"),
            @ApiResponse(responseCode = "400", description = "Solicitud invalida")
    })
    @PostMapping("/bulk/restaurar")
    public ResponseEntity<HttpStatus> restaurarBulk(@RequestBody BulkRequest req) {
        service.restaurarBulk(req.getIds());
        return ResponseEntity.ok().build();
    }

    // Eliminacion masiva
    @Operation(
            summary = "Eliminar multiples recursos definitivamente",
            description = "Elimina de forma permanente varios recursos de la papelera"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Recursos eliminados"),
            @ApiResponse(responseCode = "400", description = "No se pudieron eliminar")
    })
    @DeleteMapping("/bulk")
    public ResponseEntity<HttpStatus> eliminarBulk(@RequestBody BulkRequest req) {
        StatusResponse response = service.eliminarBulk(req.getIds());
        return response.getStatus() != null
                ? ResponseEntity.ok().build()
                : ResponseEntity.badRequest().build();
    }

    // Limpiar expirados
    @Operation(
            summary = "Eliminar recursos expirados",
            description = "Elimina automaticamente los recursos que ya superaron su fecha de expiracion"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Recursos expirados eliminados"),
            @ApiResponse(responseCode = "400", description = "No se pudieron eliminar")
    })
    @DeleteMapping("/expirados")
    public ResponseEntity<HttpStatus> eliminarExpirados() {
        StatusResponse response = service.eliminarExpirados();
        return response.getStatus() != null
                ? ResponseEntity.ok().build()
                : ResponseEntity.badRequest().build();
    }

    // Metricas
    @Operation(
            summary = "Obtener metricas de papelera",
            description = "Obtiene la cantidad de recursos en papelera agrupados por tipo para un tenant"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Metricas obtenidas"),
            @ApiResponse(responseCode = "400", description = "Tenant invalido")
    })
    @GetMapping("/metricas")
    public ResponseEntity<Map<String, Long>> metricas(@RequestParam String tenantId) {
        return ResponseEntity.ok(service.metricasPorTipo(tenantId));
    }
}
