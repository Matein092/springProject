package com.taller1.RamirezMateo.back.service;

import java.math.BigDecimal;

import com.taller1.RamirezMateo.back.model.Symptomquestion;



public interface SymptomquestionService {
	
	
	//relacion sympthom
	public Symptomquestion saveSymptomquestion(long sympquesId, String sympquesActivationanswer, 
			 String sympquesIsactive, String sympquesName,BigDecimal sympquesWeight);
	
	
	public Symptomquestion editSymptomquestion(long sympquesId, String sympquesActivationanswer, String sympquesIsactive,
			String sympquesName, BigDecimal sympquesWeight);

	
	public void save(Symptomquestion Symptomquestion);
	public void update(Symptomquestion Symptomquestion);
	public void delete(Symptomquestion Symptomquestion);
	public Iterable<Symptomquestion> findAll();
	public Symptomquestion findById(long sympollId);
	
	
}
