package com.taller1.RamirezMateo.back.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.taller1.RamirezMateo.back.model.Precondition;

@Repository
public interface PreconditionRepository extends CrudRepository<Precondition, Long>{

}
