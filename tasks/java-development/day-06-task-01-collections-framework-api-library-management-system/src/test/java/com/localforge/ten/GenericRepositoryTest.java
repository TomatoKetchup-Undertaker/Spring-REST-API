package com.localforge.ten;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GenericRepositoryTest {
    @Test void indexesSearchesAndSortsRecords() {
        GenericRepository<TaskItem> repository = new GenericRepository<>();
        repository.save(new TaskItem("2", "Zebra", "Book"));
        repository.save(new TaskItem("1", "Atlas", "Book"));
        assertEquals("Atlas", repository.findById("1").orElseThrow().name());
        assertEquals("Atlas", repository.findByCategory("book").get(0).name());
        assertEquals(2, repository.categories().size() == 1 ? repository.size() : 0);
        assertEquals("Atlas", repository.sortedByName().get(0).name());
    }

    @Test void rejectsBadSearchInput() {
        GenericRepository<TaskItem> repository = new GenericRepository<>();
        assertThrows(IllegalArgumentException.class, () -> repository.findById(" "));
        assertThrows(IllegalArgumentException.class, () -> new TaskItem("1", "", "Book"));
    }
}
