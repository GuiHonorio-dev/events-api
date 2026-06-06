package br.com.honorio.events.repository;

import org.springframework.data.repository.CrudRepository;

import br.com.honorio.events.model.User;

public interface UserRepository extends CrudRepository<User, Integer> {
  public User findByEmail(String email);
} 
