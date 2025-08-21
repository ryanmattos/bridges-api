package com.bridges.api.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRelationshipModel {
	private String uuidA;
	private String uuidB;
	private Properties properties;

	@Getter
	@Setter
	public static class Properties {
		private String picture;
	}
}
