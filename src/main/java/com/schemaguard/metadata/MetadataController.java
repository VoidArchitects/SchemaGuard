package com.schemaguard.metadata;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/metadata")
public class MetadataController {

    private final MetadataDiscoveryService discoveryService;

    public MetadataController(MetadataDiscoveryService discoveryService) {
        this.discoveryService = discoveryService;
    }

    @GetMapping("/tables")
    public DatabaseMetadata discoverTables() {
        return discoveryService.discoverTables();
    }
}