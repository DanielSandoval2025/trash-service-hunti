package cl.hunti.trash.trash_service.repository;

import cl.hunti.trash.trash_service.entity.HistorialPapeleraEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface HistorialPapeleraRepository extends JpaRepository<HistorialPapeleraEntity, UUID> {
    List<HistorialPapeleraEntity> findByPapeleraId(UUID papeleraId);

    List<HistorialPapeleraEntity> findByUsuarioId(String usuarioId);

    List<HistorialPapeleraEntity> findByAccion(String accion);
}
