package hn.com.tigo.nexus.crm.core.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.ContratoMarco;

/**
 * ContratoMarcoRepository.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-02-2019 10:10:39 AM 2019
 */
@Repository
public interface ContratoMarcoRepository extends CrudRepository<ContratoMarco, Long> {

	/**
	 * Gets the id client.
	 *
	 * @param idclient the idclient
	 * @return the id client
	 */
	@Query(value = "SELECT * FROM CONTRATOMARCO WHERE IDCLIENTE = :idclient ORDER BY ID DESC", nativeQuery = true)
	List<ContratoMarco> getIdClient(@Param("idclient") String idclient);
	
	@Query(value = "SELECT * FROM CONTRATOMARCO WHERE IDCLIENTE = :idclient AND CURRENT_DATE BETWEEN fechainiciocontrato AND fechafincontrato", nativeQuery = true)
	List<ContratoMarco> getContratoVigente(@Param("idclient") String idclient);

}
