package com.bridges.api.projection;

import com.bridges.api.entity.Person;

import java.util.List;

public record BridgePath( List<Person> bridge, int span ) {
}
