package hn.com.tigo.nexus.crm.core.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import hn.com.tigo.nexus.crm.core.model.AccountServiceView;
import hn.com.tigo.nexus.crm.core.model.PlantillaProductsModel;
import hn.com.tigo.nexus.crm.core.repository.AccountServiceViewRepo;
import hn.com.tigo.nexus.crm.core.repository.PlantillaProductsRepo;

/**
 * PlantillaProductsService.
 *
 * @author Rene Omar Orellana <mailto:rorellana@hgnsystems.com />
 * @version 1.0.0
 * @see
 * @since Sep 30, 2019
 */
@Service
@Transactional
public class PlantillaProductsService {

	/** Attribute that determine repository. */
	@Autowired
	private PlantillaProductsRepo repository;

	/** Attribute that determine accountServiceViewRepo. */
	@Autowired
	private AccountServiceViewRepo accountServiceViewRepo;

	/**
	 * Gets the plantilla by id.
	 *
	 * @param id the id
	 * @return the PlantillaProducto by id
	 */
	public PlantillaProductsModel getPlantillaById(Long id) {
		return repository.findById(id).orElse(null);
	}

	/**
	 * List all.
	 *
	 * @return the list
	 */
	public List<PlantillaProductsModel> listAll() {
		final List<PlantillaProductsModel> resource = new ArrayList<>();
		this.repository.findAll().forEach(resource::add);
		return resource;
	}

	/**
	 * Save plantilla.
	 *
	 * @param plantilla the plantilla
	 * @return the plantilla
	 */
	public PlantillaProductsModel savePlantilla(PlantillaProductsModel plantilla) {
		this.repository.save(plantilla);
		return plantilla;
	}

	/**
	 * Delete plantilla products.
	 *
	 * @param entity the entity
	 */
	public void deletePlantillaProducts(final PlantillaProductsModel entity) {
		this.repository.delete(entity);
	}

	/**
	 * Gets the plantilla products by name.
	 *
	 * @param name the name
	 * @return the plantilla products by name
	 */
	public PlantillaProductsModel getPlantillaProductsByName(final String name) {
		return this.repository.getPlantillaProductsByName(name);
	}

	/**
	 * Gets the account product.
	 *
	 * @param product the product
	 * @return the account product
	 */
	public List<AccountServiceView> getAccountProduct(final long product) {
		return this.accountServiceViewRepo.getAccountProduct(product);
	}

}
