package hn.com.tigo.nexus.crm.core.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.DetallePresupuesto;

/**
 * BudgetDetailRepository.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-10-2019 11:56:16 AM 2019
 */
@Repository
public interface BudgetDetailRepository extends CrudRepository<DetallePresupuesto, Long> {

	/**
	 * Gets the budget detail assets.
	 *
	 * @param idclient the idclient
	 * @param account  the account
	 * @param init     the init
	 * @param end      the end
	 * @return the budget detail assets
	 */
	@Query(value = "SELECT * FROM DETALLE_PRESUPUESTO_GLOBAL WHERE IDCLIENTE = :idclient AND CUENTA_SERVICIO = :account AND (FECHA BETWEEN :init AND :end) ORDER BY ID DESC", nativeQuery = true)
	List<DetallePresupuesto> getBudgetDetailAssets(@Param("idclient") String idclient, @Param("account") String account,
			@Param("init") Date init, @Param("end") Date end);

	/**
	 * Gets the budget detail assets.
	 *
	 * @param idclient the idclient
	 * @param account  the account
	 * @return the budget detail assets
	 */
	@Query(value = "SELECT * FROM DETALLE_PRESUPUESTO_GLOBAL WHERE IDCLIENTE = :idclient AND CUENTA_SERVICIO = :account ORDER BY ID DESC", nativeQuery = true)
	List<DetallePresupuesto> getBudgetDetailAssets(@Param("idclient") String idclient,
			@Param("account") String account);

	/**
	 * Gets the budget detail assets by transaction.
	 *
	 * @param transaction the transaction
	 * @return the budget detail assets by transaction
	 */
	@Query(value = "SELECT * FROM DETALLE_PRESUPUESTO_GLOBAL WHERE TRANSACCION = :transaction ORDER BY ID DESC", nativeQuery = true)
	List<DetallePresupuesto> getBudgetDetailAssetsByTransaction(@Param("transaction") String transaction);

	/**
	 * Delete detail by id's
	 * @param idclient
	 * @param account
	 */
	@Modifying
	@Query(value = "DELETE FROM DETALLE_PRESUPUESTO_GLOBAL WHERE IDCLIENTE = :idclient AND CUENTA_SERVICIO = :account", nativeQuery = true)
	void deleteByClientAccount(@Param("idclient") String idclient, @Param("account") String account);

}
