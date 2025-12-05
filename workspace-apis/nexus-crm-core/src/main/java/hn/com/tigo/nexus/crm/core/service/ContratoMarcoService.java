/*
 * 
 */
package hn.com.tigo.nexus.crm.core.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import hn.com.tigo.nexus.crm.core.model.ContratoMarco;
import hn.com.tigo.nexus.crm.core.repository.ContratoMarcoRepository;

/**
 * ContratoMarcoService.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-02-2019 10:13:37 AM 2019
 */
@Service
@Transactional
public class ContratoMarcoService {

	/** Attribute that determine repository. */
	@Autowired
	private ContratoMarcoRepository repository;

	/**
	 * Gets the id client.
	 *
	 * @param idclient the idclient
	 * @return the id client
	 */
	public List<ContratoMarco> getIdClient(final String idclient) {
		return this.repository.getIdClient(idclient);
	}

	/**
	 * Save or update.
	 *
	 * @param contratoMarco the contrato marco
	 * @return the contrato marco
	 */
	public ContratoMarco saveOrUpdate(ContratoMarco contratoMarco) {
		this.repository.save(contratoMarco);
		return contratoMarco;
	}

	/**
	 * Delet contrato marco.
	 *
	 * @param entity the entity
	 */
	public void deletContratoMarco(final ContratoMarco entity) {
		this.repository.delete(entity);
	}

	/**
	 * Gets the by id.
	 *
	 * @param id the id
	 * @return the by id
	 */
	public ContratoMarco getById(Long id) {
		return this.repository.findById(id).orElse(null);
	}

	
	/**
	 * Get the ContratoVigente
	 * 
	 * @param idclient
	 * @return the ContraVigente
	 */
	public List<ContratoMarco> getContratoVigente(final String idclient) {
		return this.repository.getContratoVigente(idclient);
		
	}
}
