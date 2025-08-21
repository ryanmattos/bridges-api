package com.bridges.api.repository;

import com.bridges.api.entity.Person;
import com.bridges.api.projection.BridgePath;
import com.bridges.api.projection.BridgeSpan;
import org.springframework.data.neo4j.repository.ReactiveNeo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface BridgeRepository extends ReactiveNeo4jRepository<Person, UUID> {
	@Query( """
			MATCH p=(a:Person)-[:KNOWS*1..]-(b:Person)
			WHERE toLower(a.name) = toLower($name1)
			AND toLower(b.name) = toLower($name2)
			RETURN a.name AS person, b.name AS other, length(p) AS handshakes
			ORDER BY handshakes ASC LIMIT 1
			""")
	Mono<BridgeSpan> getBridgeSpan( String name1, String name2 );

	@Query( """
			MATCH p=shortestPath((a:Person)-[r:KNOWS*1..]-(b:Person))
			WHERE toLower(a.name) = toLower($name1)
			AND toLower(b.name) = toLower($name2)
			RETURN nodes(p) AS bridge, length(p) AS span
			ORDER BY span ASC LIMIT 1
			""")
	Mono<BridgePath> getBridgePath( String name1, String name2 );
}
