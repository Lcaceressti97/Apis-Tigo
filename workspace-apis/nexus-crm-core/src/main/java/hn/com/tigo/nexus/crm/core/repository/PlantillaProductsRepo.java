package hn.com.tigo.nexus.crm.core.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.PlantillaProductsModel;

/**
 * PlantillaProductsRepo.
 *
 * @author Rene Omar Orellana <mailto:rorellana@hgnsystems.com />
 * @version 1.0.0
 * @see 
 * @since Sep 30, 2019
 */
@Repository
public interface PlantillaProductsRepo extends CrudRepository<PlantillaProductsModel, Long> {

	/**
	 * Gets the plantilla products by name.
	 *
	 * @param name the name
	 * @return the plantilla products by name
	 */
	@Query(value = "SELECT * FROM PLANTILLA_PRODUCTOS WHERE NAME = :name", nativeQuery = true)
	PlantillaProductsModel getPlantillaProductsByName(@Param("name") String name);

}
