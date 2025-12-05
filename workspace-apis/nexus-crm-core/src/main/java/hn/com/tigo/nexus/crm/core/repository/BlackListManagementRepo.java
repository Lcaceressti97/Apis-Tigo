/**
 * 
 */
package hn.com.tigo.nexus.crm.core.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.BlackListManagement;

/**
 * BlackListManagementRepo.
 *
 * @author Rene Orelana <mailto:rorellana@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 2019-12-11
 */
@Repository
public interface BlackListManagementRepo extends CrudRepository<BlackListManagement, Long> {

	/**
	 * List by account_service.
	 *
	 * @param account the account
	 * @return the account service product
	 */
	@Query(value = "SELECT * FROM BLACK_LIST_MANAGEMENT WHERE ACCOUNT_SERVICES = :account AND STATUS = 1 ORDER BY CREATED DESC LIMIT 1", nativeQuery = true)
	List<BlackListManagement> listByAccountServices(@Param("account") String account);

	/**
	 * List by account_billing.
	 *
	 * @param account the account
	 * @return the list
	 */
	@Query(value = "SELECT * FROM BLACK_LIST_MANAGEMENT WHERE ACCOUNT_BILLING = :account AND STATUS = 1 ORDER BY CREATED DESC LIMIT 1", nativeQuery = true)
	List<BlackListManagement> listByAccountBilling(@Param("account") String account);

	/**
	 * List by serie.
	 *
	 * @param serie the serie
	 * @return the list
	 */
	@Query(value = "SELECT * FROM BLACK_LIST_MANAGEMENT WHERE SERIE = :serie AND STATUS = 1 ORDER BY CREATED DESC LIMIT 1", nativeQuery = true)
	List<BlackListManagement> listBySerie(@Param("serie") String serie);

}
