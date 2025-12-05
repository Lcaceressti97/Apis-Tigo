package hn.com.tigo.nexus.crm.core.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.PresupuestoGlobalLog;

/**
 * BudgetLogRepository.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-10-2019 11:58:54 AM 2019
 */
@Repository
public interface BudgetLogRepository extends CrudRepository<PresupuestoGlobalLog, Long> {

	/**
	 * Gets the budget detail.
	 *
	 * @param idclient the idclient
	 * @param account  the account
	 * @return the budget detail
	 */
	@Query(value = "SELECT * FROM PRESUPUESTO_GLOBAL_LOG WHERE IDCLIENTE = :idclient AND CUENTA_SERVICIO = :account ORDER BY ID DESC", nativeQuery = true)
	List<PresupuestoGlobalLog> getBudgetDetail(@Param("idclient") String idclient, @Param("account") String account);

}
