package com.bridges.api.service;

import com.bridges.api.projection.BridgePath;
import com.bridges.api.projection.BridgeSpan;
import com.bridges.api.repository.BridgeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
public class BridgeService {
	private final BridgeRepository repository;

	public Mono<BridgeSpan> getSpan( String person, String other ) {
		return repository.getBridgeSpan( person, other );
	}

	public Mono<BridgePath> getPath( String person, String other ) {
		return repository.getBridgePath( person, other );
	}
}
