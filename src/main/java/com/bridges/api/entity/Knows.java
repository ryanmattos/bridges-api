package com.bridges.api.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.RelationshipId;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;

@Getter
@Setter
@RelationshipProperties
public class Knows {
	@RelationshipId
	private Long id;

	@Property( "picture" )
	private String picture;

	@TargetNode
	private Person person;

	public Knows( String picture, Person person ) {
		this.picture = picture;
		this.person = person;
	}
}
