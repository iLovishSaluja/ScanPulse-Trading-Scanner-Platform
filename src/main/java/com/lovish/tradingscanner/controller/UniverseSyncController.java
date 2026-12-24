package com.lovish.tradingscanner.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lovish.tradingscanner.enums.StockUniverse;
import com.lovish.tradingscanner.service.StockUniverseTokenSyncService;

@RestController
@RequestMapping("/admin/universe")
public class UniverseSyncController {

    private final StockUniverseTokenSyncService syncService;

    public UniverseSyncController(
            StockUniverseTokenSyncService syncService) {

        this.syncService = syncService;
    }

    @PostMapping("/sync/{universe}")
    public ResponseEntity<String> sync(
            @PathVariable StockUniverse universe) {

        syncService.syncUniverse(universe);

        return ResponseEntity.ok(
                "Universe synchronized successfully: "
                        + universe);
    }
}