package cl.hunti.trash.trash_service.repository;

import cl.hunti.trash.trash_service.entity.PapeleraEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface PapeleraRepository extends JpaRepository<PapeleraEntity, UUID> {

    List<PapeleraEntity> findByUsuarioId(String usuarioId);

    List<PapeleraEntity> findByUsuarioIdAndTipo(String usuarioId, String tipo);

    List<PapeleraEntity> findByUsuarioIdAndTipoAndTenantId(String usuarioId, String tipo, String tenantId);

    List<PapeleraEntity> findByExpiraEnBefore(LocalDateTime now);

    @Query("""
       SELECT p.tipo, COUNT(p)
       FROM PapeleraEntity p
       WHERE p.tenantId = :tenantId
       GROUP BY p.tipo
    """)
    List<Object[]> contarPorTipo(@Param("tenantId") String tenantId);
}
