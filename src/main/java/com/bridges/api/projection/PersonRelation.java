package com.bridges.api.projection;

import com.bridges.api.entity.Person;

import java.util.List;

public record PersonRelation( Person person, List<Person> known ) {}
