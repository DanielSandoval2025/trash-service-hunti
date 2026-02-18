package cl.hunti.trash.trash_service.dto;

import java.util.List;
import java.util.UUID;

public class BulkRequest {
    private List<UUID> ids;

    public List<UUID> getIds() {
        return ids;
    }

    public void setIds(List<UUID> ids) {
        this.ids = ids;
    }
}
