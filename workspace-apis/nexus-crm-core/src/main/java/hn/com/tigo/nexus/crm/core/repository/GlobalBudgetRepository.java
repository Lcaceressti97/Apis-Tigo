package hn.com.tigo.nexus.crm.core.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.PresupuestoCompositeKey;
import hn.com.tigo.nexus.crm.core.model.PresupuestoGlobal;

/**
 * GlobalBudgetRepository.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-10-2019 11:58:26 AM 2019
 */
@Repository
public interface GlobalBudgetRepository extends CrudRepository<PresupuestoGlobal, PresupuestoCompositeKey> {

	/**
	 * Gets the budget by id client.
	 *
	 * @param idclient the idclient
	 * @return the budget by id client
	 */
	@Query(value = "SELECT * FROM PRESUPUESTO_GLOBAL WHERE IDCLIENTE = :idclient", nativeQuery = true)
	List<PresupuestoGlobal> getBudgetByIdClient(@Param("idclient") String idclient);

	/**
	 * Validate budget.
	 *
	 * @param idclient the idclient
	 * @param account the account
	 * @return the presupuesto global
	 */
	@Query(value = "SELECT * FROM PRESUPUESTO_GLOBAL WHERE IDCLIENTE = :idclient AND CUENTA_SERVICIO = :account", nativeQuery = true)
	PresupuestoGlobal validateBudget(@Param("idclient") String idclient, @Param("account") String account);
	
	/**
	 * Delete detail by id's
	 * @param idclient
	 * @param account
	 */
	@Modifying
	@Query(value = "DELETE FROM PRESUPUESTO_GLOBAL WHERE IDCLIENTE = :idclient AND CUENTA_SERVICIO = :account" , nativeQuery = true)
	void deleteByClientAccount(@Param("idclient") String idclient, @Param("account") String account);

}
