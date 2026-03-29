package com.example.rewind;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Person {

  private final String name;
  private final String id;
  public String getId() {
    return id;
  }

  @JsonCreator
  public Person(
    @JsonProperty("name") String name, @JsonProperty("id") String id) {
    
    this.name = name;
    this.id = (id == null || id.isBlank()) ? UUID.randomUUID().toString() : id;
  }

  public String getName() {
    return name;
  }
}
