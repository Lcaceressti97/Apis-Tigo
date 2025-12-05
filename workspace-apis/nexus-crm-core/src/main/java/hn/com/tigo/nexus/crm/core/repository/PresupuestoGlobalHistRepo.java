package hn.com.tigo.nexus.crm.core.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.PresupuestoGlobalHist;

/**
 * The class PresupuestoGlobalHistRepo.
 *
 * @author Rene Orellana : rorellana@hngsystems.com
 * @version 1.0.0
 * @since Nov 8, 2021
 */
@Repository
public interface PresupuestoGlobalHistRepo extends CrudRepository<PresupuestoGlobalHist, Long> {

	/**
	 * Gets the history by client.
	 *
	 * @param idclient the idclient
	 * @return the history by client
	 */
	@Query(value = "SELECT * FROM PRESUPUESTO_GLOBAL_HIST WHERE IDCLIENTE = :idclient", nativeQuery = true)
	List<PresupuestoGlobalHist> getHistoryByClient(@Param("idclient") String idclient);
}
