package com.bridges.api.repository;

import com.bridges.api.entity.Person;
import com.bridges.api.projection.PersonRelation;
import org.springframework.data.neo4j.repository.ReactiveNeo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface PersonRepository extends ReactiveNeo4jRepository<Person, UUID> {
	Flux<Person> findOneByName( String name );

	@Query( """
			MATCH (a:Person)-[r:KNOWS]-(b:Person)
			WHERE toLower(a.name) CONTAINS toLower($name)
			RETURN a AS person, collect(b) AS known
			""")
	Flux<PersonRelation> findRelations( String name );

	@Query( """
			MATCH (a:Person {uuid: $auuid})
			MATCH (b:Person {uuid: $buuid})
			MERGE (a)-[r:KNOWS]-(b)
			ON CREATE SET r.picture = $pic
			ON MATCH SET r.picture = $pic
			RETURN r
			""")
	Mono<Person> merge( String auuid, String buuid, String pic );
}
