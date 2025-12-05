package hn.com.tigo.nexus.crm.core.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.ParametrosPlantillaModel;

/**
 * ParametrosPlantillaRepo.
 *
 * @author Rene Omar Orellana <mailto:rorellana@hgnsystems.com />
 * @version 1.0.0
 * @see
 * @since Sep 30, 2019
 */
@Repository
public interface ParametrosPlantillaRepo extends CrudRepository<ParametrosPlantillaModel, Long> {

	/**
	 * Gets the plantilla parametros by name.
	 *
	 * @param name      the name
	 * @param idProduct the id product
	 * @return the plantilla parametros by name
	 */
	@Query(value = "SELECT * FROM PARAMETROS_PLANTILLA WHERE NAME = :name and ID_PRODUCT = :idProduct", nativeQuery = true)
	ParametrosPlantillaModel getPlantillaParametrosByName(@Param("name") String name,
			@Param("idProduct") long idProduct);
	
	/**
	 * Gets the plantilla parametros by product.
	 *
	 * @param name      the name
	 * @param idProduct the id product
	 * @return the plantilla parametros by name
	 */
	@Query(value = "SELECT B.* FROM PARAMETROS_PLANTILLA B INNER JOIN PLANTILLA_PRODUCTOS A ON A.ID = B.ID_PRODUCT WHERE B.ID_PRODUCT = :idProduct", nativeQuery = true)
	List<ParametrosPlantillaModel> getPlantillaParametrosByProduct(@Param("idProduct") long idProduct);

}
