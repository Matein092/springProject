package com.taller1.RamirezMateo.back.service;

import java.util.Optional;

import com.taller1.RamirezMateo.back.model.FevInstitution;

public interface FevInstitutionService {

	public Iterable<FevInstitution> findAll();
	
	public FevInstitution save(FevInstitution fevInstitution);
	
	public void delete(FevInstitution fevInstitution);
	
	public Optional<FevInstitution> findById(long id);
}