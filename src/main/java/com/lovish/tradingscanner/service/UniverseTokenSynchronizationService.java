package com.lovish.tradingscanner.service;

import org.springframework.stereotype.Service;

import com.lovish.tradingscanner.enums.StockUniverse;

@Service
public class UniverseTokenSynchronizationService {

	private final StockUniverseTokenSyncService tokenSyncService;

	public UniverseTokenSynchronizationService(StockUniverseTokenSyncService tokenSyncService) {
		this.tokenSyncService = tokenSyncService;
	}

	public void synchronizeAllUniverses() {

		for (StockUniverse universe : StockUniverse.values()) {

			try {
				System.out.println("Starting token synchronization for universe: " + universe);

				tokenSyncService.syncUniverse(universe);

			} catch (Exception e) {

				System.out.println("Universe synchronization failed for " + universe + " -> " + e.getMessage());
			}
		}
	}
}