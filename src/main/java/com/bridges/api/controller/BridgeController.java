package com.bridges.api.controller;

import com.bridges.api.projection.BridgePath;
import com.bridges.api.projection.BridgeSpan;
import com.bridges.api.service.BridgeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping( "/bridge" )
@AllArgsConstructor
public class BridgeController {
	private final BridgeService service;

	@GetMapping( "/span" )
	Mono<BridgeSpan> getSpan( @RequestParam String person, @RequestParam String other ) {
		return service.getSpan( person, other );
	}

	@GetMapping( "/path" )
	Mono<BridgePath> getPath( @RequestParam String person, @RequestParam String other ) {
		return service.getPath( person, other );
	}
}
