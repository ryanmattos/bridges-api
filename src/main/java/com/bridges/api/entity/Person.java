package com.bridges.api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
//@NoArgsConstructor
//@AllArgsConstructor
@Node( "Person" )
public class Person {
	@Id
	private final UUID uuid;

	@Property("name")
	private final String name;

	@JsonIgnore
	@Relationship(type = "KNOWS", direction = Relationship.Direction.OUTGOING)
	private Set<Knows> knows = new HashSet<>();

	public Person( UUID uuid, String name ) {
		this.uuid = Optional.ofNullable( uuid ).orElse( UUID.randomUUID() );
		this.name = name;
	}
}
