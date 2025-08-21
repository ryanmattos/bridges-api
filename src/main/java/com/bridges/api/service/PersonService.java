package com.bridges.api.service;

import com.bridges.api.entity.Person;
import com.bridges.api.model.CreateRelationshipModel;
import com.bridges.api.projection.PersonRelation;
import com.bridges.api.repository.PersonRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@AllArgsConstructor
public class PersonService {
	private final PersonRepository personRepository;

	public Mono<Person> createOrUpdatePerson( Person person ) {
		return personRepository.save( person );
	}

	public Mono<Person> createRelationship( CreateRelationshipModel model ) {
		return personRepository.merge( model.getUuidA(), model.getUuidB(), model.getProperties().getPicture());
	}

	public Flux<Person> getPerson() {
		return personRepository.findAll();
	}

	public Flux<PersonRelation> findRelations( String name ) {
		return personRepository.findRelations( name );
	}

	public Flux<Person> findOneByName( String name ) {
		return personRepository.findOneByName( name );
	}

	public Mono<Void> deleteByUUID( UUID uuid ) {
		return personRepository.deleteById( uuid );
	}
}
