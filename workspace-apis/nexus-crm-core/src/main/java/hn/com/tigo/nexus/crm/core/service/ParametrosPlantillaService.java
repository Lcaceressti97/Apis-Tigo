package hn.com.tigo.nexus.crm.core.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import hn.com.tigo.nexus.crm.core.model.ParametrosPlantillaModel;
import hn.com.tigo.nexus.crm.core.repository.ParametrosPlantillaRepo;

/**
 * ParametrosPlantillaService.
 *
 * @author Rene Omar Orellana <mailto:rorellana@hgnsystems.com />
 * @version 1.0.0
 * @see
 * @since Sep 30, 2019
 */
@Service
@Transactional
public class ParametrosPlantillaService {

	/** Attribute that determine repository. */
	@Autowired
	private ParametrosPlantillaRepo repository;

	/**
	 * Gets the plantilla by id.
	 *
	 * @param id the id
	 * @return the plantilla by id
	 */
	public ParametrosPlantillaModel getPlantillaById(Long id) {
		return repository.findById(id).orElse(null);
	}

	/**
	 * List all.
	 *
	 * @return the list
	 */
	public List<ParametrosPlantillaModel> listAll() {
		final List<ParametrosPlantillaModel> resource = new ArrayList<>();
		this.repository.findAll().forEach(resource::add);
		return resource;
	}

	/**
	 * Save plantilla.
	 *
	 * @param entity the entity
	 * @return the parametros plantilla model
	 */
	public ParametrosPlantillaModel savePlantilla(ParametrosPlantillaModel entity) {
		this.repository.save(entity);
		return entity;
	}

	/**
	 * Delete parametros plantilla.
	 *
	 * @param entity the entity
	 */
	public void deleteParametrosPlantilla(final ParametrosPlantillaModel entity) {
		this.repository.delete(entity);
	}

	/**
	 * Gets the plantilla parametros by name.
	 *
	 * @param name      the name
	 * @param idProduct the id product
	 * @return the plantilla parametros by name
	 */
	public ParametrosPlantillaModel getPlantillaParametrosByName(final String name, final long idProduct) {
		return this.repository.getPlantillaParametrosByName(name, idProduct);
	}
	
	/**
	 * List by Id_Product.
	 *
	 * @return the list
	 */
	public List<ParametrosPlantillaModel> listByProduct(final long idProduct) {
		final List<ParametrosPlantillaModel> resource = this.repository.getPlantillaParametrosByProduct(idProduct);
		return resource;
	}

}
