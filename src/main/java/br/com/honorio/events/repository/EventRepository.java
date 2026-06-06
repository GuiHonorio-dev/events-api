package br.com.honorio.events.repository;

import org.springframework.data.repository.CrudRepository;

import br.com.honorio.events.model.Event;

public interface EventRepository extends CrudRepository<Event, Integer> {
  public Event findByPrettyName(String prettyName);
}
