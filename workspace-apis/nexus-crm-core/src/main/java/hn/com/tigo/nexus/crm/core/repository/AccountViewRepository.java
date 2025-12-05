package hn.com.tigo.nexus.crm.core.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.AccountView;

/**
 * AccountViewRepository.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-30-2019 10:18:19 AM 2019
 */
@Repository
public interface AccountViewRepository extends CrudRepository<AccountView, Long> {

	/**
	 * Gets the list.
	 *
	 * @param account   the account
	 * @param idProduct the id product
	 * @return the list
	 */
	@Query(value = "SELECT * FROM NEXUS_VW_ACCOUNT WHERE ID_ACCOUNT = :account AND ID_PRODUCT = :idProduct", nativeQuery = true)
	List<AccountView> getList(@Param("account") String account, @Param("idProduct") long idProduct);
	
	/**
	 * Gets the list.
	 *
	 * @param account   the account
	 * @param idProduct the id product
	 * @return the list
	 */
	@Query(value = "select * from NEXUS_VW_ACCOUNT order by id_account", nativeQuery = true)
	List<AccountView> getAccountWithProducts();

}
