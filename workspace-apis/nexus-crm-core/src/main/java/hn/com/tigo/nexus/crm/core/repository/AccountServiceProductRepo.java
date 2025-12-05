package hn.com.tigo.nexus.crm.core.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.AccountServiceProduct;

/**
 * AccountServiceProductRepo.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-15-2019 09:49:45 AM 2019
 */
@Repository
public interface AccountServiceProductRepo extends CrudRepository<AccountServiceProduct, Long> {

	/**
	 * Validate.
	 *
	 * @param account   the account
	 * @param idProduct the id product
	 * @param parameter the parameter
	 * @return the account service product
	 */
	@Query(value = "SELECT * FROM ACCOUNT_SERVICE_PRODUCT WHERE ID_ACCOUNT = :account AND ID_PRODUCT = :idProduct AND ID_PARAM = :parameter", nativeQuery = true)
	AccountServiceProduct validate(@Param("account") String account, @Param("idProduct") long idProduct,
			@Param("parameter") long parameter);

	/**
	 * Validate.
	 *
	 * @param account   the account
	 * @param idProduct the id product
	 * @return the account service product
	 */
	@Query(value = "SELECT * FROM ACCOUNT_SERVICE_PRODUCT WHERE ID_ACCOUNT = :account AND ID_PRODUCT = :idProduct", nativeQuery = true)
	List<AccountServiceProduct> validate(@Param("account") String account, @Param("idProduct") long idProduct);

	/**
	 * Delete account.
	 *
	 * @param account   the account
	 * @param idProduct the id product
	 */
	@Modifying
	@Query(value = "DELETE FROM ACCOUNT_SERVICE_PRODUCT WHERE ID_ACCOUNT = :account AND ID_PRODUCT = :idProduct", nativeQuery = true)
	void deleteAccount(@Param("account") String account, @Param("idProduct") long idProduct);

	/**
	 * List byproduct.
	 *
	 * @param idProduct the id product
	 * @return the list
	 */
	@Query(value = "SELECT * FROM ACCOUNT_SERVICE_PRODUCT WHERE ID_PRODUCT = :idProduct", nativeQuery = true)
	List<AccountServiceProduct> listByproduct(@Param("idProduct") long idProduct);

}
