package com.bridges.api.controller;

import com.bridges.api.entity.Person;
import com.bridges.api.model.CreateRelationshipModel;
import com.bridges.api.projection.PersonRelation;
import com.bridges.api.service.PersonService;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping( "/person" )
@AllArgsConstructor
public class PersonController {
	private final PersonService service;

	@PutMapping
	Mono<Person> createOrUpdatePerson( @RequestBody Person person ) {
		return service.createOrUpdatePerson( person );
	}

	@PostMapping("/relationship")
	Mono<Person> createRelationship( @RequestBody CreateRelationshipModel model ) {
		return service.createRelationship( model );
	}

	@GetMapping( "/relations" )
	Flux<PersonRelation> findRelations( @RequestParam String name ) {
		return service.findRelations( name );
	}

	@GetMapping( "/by-name" )
	Flux<Person> findOneByName( @RequestParam String name ) {
		return service.findOneByName( name );
	}

	@GetMapping(value = "/", produces = MediaType.TEXT_EVENT_STREAM_VALUE )
	Flux<Person> getPerson() {
		return service.getPerson();
	}

	@DeleteMapping( "/{uuid}" )
	Mono<Void> delete( @PathVariable UUID uuid ) {
		return service.deleteByUUID( uuid );
	}
}
