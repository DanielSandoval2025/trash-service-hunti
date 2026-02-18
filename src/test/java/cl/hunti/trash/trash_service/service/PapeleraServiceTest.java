package cl.hunti.trash.trash_service.service;

import cl.hunti.trash.trash_service.dto.*;
import cl.hunti.trash.trash_service.entity.*;
import cl.hunti.trash.trash_service.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PapeleraServiceTest {

    @Mock
    private PapeleraRepository papeleraRepository;

    @Mock
    private HistorialPapeleraRepository historialPapeleraRepository;

    @InjectMocks
    private PapeleraService service;

    @Test
    void enviarAPapelera() {
        EnviarPapeleraRequest req = new EnviarPapeleraRequest();
        req.setDiasRetencion(10);
        req.setUsuarioId("user1");

        StatusResponse response = service.enviarAPapelera(req);

        assertEquals("OK", response.getStatus());
        verify(papeleraRepository, times(1)).save(any(PapeleraEntity.class));
        verify(historialPapeleraRepository, times(1)).save(any(HistorialPapeleraEntity.class));
    }

    @Test
    void listar() {
        when(papeleraRepository.findByUsuarioId("u1")).thenReturn(List.of(new PapeleraEntity()));

        List<PapeleraResponse> result = service.listar("u1", null, null);

        assertFalse(result.isEmpty());
        verify(papeleraRepository).findByUsuarioId("u1");
    }

    @Test
    void buscarPorId() {
        UUID idEsperado = UUID.randomUUID();
        PapeleraEntity entity = new PapeleraEntity();
        entity.setId(idEsperado);

        // DEBUG: Verifica si la entidad realmente tiene el ID antes del mock
        System.out.println("ID en Entidad: " + entity.getId());

        when(papeleraRepository.findById(idEsperado)).thenReturn(Optional.of(entity));

        PapeleraResponse response = service.buscarPorId(idEsperado);

        // DEBUG: Verifica si el DTO recibió el ID
        System.out.println("ID en Response: " + response.getId());

        assertEquals(idEsperado, response.getId(), "El ID devuelto debe coincidir");
    }

    @Test
    void restaurar() {
        UUID id = UUID.randomUUID();
        PapeleraEntity entity = new PapeleraEntity();
        entity.setId(id);
        entity.setEstado("ELIMINADO");
        entity.setUsuarioId("user1");

        when(papeleraRepository.findById(id)).thenReturn(Optional.of(entity));

        // IMPORTANTE: Mockito debe devolver la entidad para que el map() tenga datos
        when(papeleraRepository.save(any(PapeleraEntity.class))).thenAnswer(i -> i.getArguments()[0]);

        PapeleraResponse response = service.restaurar(id, "FAIL");

        assertNotNull(response);
        assertEquals("ACTIVO", response.estado); // Usamos .estado porque es público
    }

    @Test
    void eliminarDefinitivo() {
        UUID id = UUID.randomUUID();

        StatusResponse response = service.eliminarDefinitivo(id);

        assertEquals("OK", response.getStatus());
        verify(papeleraRepository, atLeastOnce()).deleteById(id);
    }

    @Test
    void restaurarBulk() {
        UUID id = UUID.randomUUID();
        PapeleraEntity entity = new PapeleraEntity();
        entity.setId(id);
        entity.setUsuarioId("user1"); // Necesario para el registrarLog
        entity.setEstado("ELIMINADO");

        when(papeleraRepository.findById(id)).thenReturn(Optional.of(entity));
        when(papeleraRepository.save(any(PapeleraEntity.class))).thenReturn(entity);

        service.restaurarBulk(List.of(id));

        verify(papeleraRepository).save(argThat(p -> p.getEstado().equals("ACTIVO")));
    }

    @Test
    void eliminarBulk() {
        UUID id = UUID.randomUUID();

        StatusResponse response = service.eliminarBulk(List.of(id));

        assertEquals("OK", response.getStatus());
        verify(papeleraRepository, atLeastOnce()).deleteById(id);
    }

    @Test
    void eliminarExpirados() {
        PapeleraEntity e = new PapeleraEntity();
        e.setId(UUID.randomUUID());
        when(papeleraRepository.findByExpiraEnBefore(any())).thenReturn(List.of(e));

        service.eliminarExpirados();

        verify(papeleraRepository, atLeastOnce()).deleteById(e.getId());
    }
    @Test
    void metricasPorTipo() {
        Object[] fila1 = new Object[]{"DOCUMENTO", 5L};
        Object[] fila2 = new Object[]{"IMAGEN", 10L};
        List<Object[]> datosSimulados = List.of(fila1, fila2);

        when(papeleraRepository.contarPorTipo("tenant-123")).thenReturn(datosSimulados);

        Map<String, Long> resultado = service.metricasPorTipo("tenant-123");

        assertNotNull(resultado);
        assertEquals(2, resultado.size(), "Debería haber 2 tipos de recursos");
        assertEquals(5L, resultado.get("DOCUMENTO"));
        assertEquals(10L, resultado.get("IMAGEN"));
    }
}