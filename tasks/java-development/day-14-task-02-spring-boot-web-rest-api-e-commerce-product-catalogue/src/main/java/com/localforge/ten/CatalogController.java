package com.localforge.ten;

import java.net.URI;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "${app.cors-origin:http://localhost:3000}")
public class CatalogController {
    private final CatalogService service;
    public CatalogController(CatalogService service) { this.service = service; }

    @GetMapping public List<ItemResponse> list(@RequestParam(required = false) String query) { return service.list(query); }
    @GetMapping("/{id}") public ItemResponse get(@PathVariable long id) { return service.get(id); }
    @PostMapping public ResponseEntity<ItemResponse> create(@Valid @RequestBody ItemRequest request) {
        ItemResponse created = service.create(request);
        return ResponseEntity.created(URI.create("/api/items/" + created.id())).body(created);
    }
}
