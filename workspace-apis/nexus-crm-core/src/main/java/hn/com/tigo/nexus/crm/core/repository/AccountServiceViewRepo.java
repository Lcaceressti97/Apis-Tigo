package hn.com.tigo.nexus.crm.core.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.AccountServiceView;

/**
 * AccountServiceViewRepo.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-15-2019 10:38:37 AM 2019
 */
@Repository
public interface AccountServiceViewRepo extends CrudRepository<AccountServiceView, Long> {

	/**
	 * Gets the account product.
	 *
	 * @param product the product
	 * @return the account product
	 */
	@Query(value = "SELECT * FROM NEXUS_VW_ACCOUNT_SERVICE WHERE ID_PRODUCT = :product", nativeQuery = true)
	List<AccountServiceView> getAccountProduct(@Param("product") long product);

}
