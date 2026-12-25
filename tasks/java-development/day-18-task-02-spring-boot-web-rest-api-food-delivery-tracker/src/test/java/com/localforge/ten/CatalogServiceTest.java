package com.localforge.ten;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CatalogServiceTest {
    @Test void createsFiltersAndLoadsItems() {
        CatalogService service = new CatalogService();
        ItemResponse created = service.create(new ItemRequest("Notebook", "Stationery"));
        assertEquals(created, service.get(created.id()));
        assertEquals(1, service.list("note").size());
        assertTrue(service.list("missing").isEmpty());
    }

    @Test void reportsMissingIdsAndInvalidRequestsClearly() {
        CatalogService service = new CatalogService();
        assertThrows(ItemNotFoundException.class, () -> service.get(9));
        assertThrows(IllegalArgumentException.class, () -> service.create(new ItemRequest(" ", "x")));
    }
}
