package hn.com.tigo.nexus.crm.core.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import hn.com.tigo.nexus.crm.core.model.AccountServiceProduct;
import hn.com.tigo.nexus.crm.core.model.AccountView;
import hn.com.tigo.nexus.crm.core.repository.AccountServiceProductRepo;
import hn.com.tigo.nexus.crm.core.repository.AccountViewRepository;

/**
 * AccountProductService.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-15-2019 09:52:17 AM 2019
 */
@Service
@Transactional
public class AccountProductService {

	/** Attribute that determine repository. */
	@Autowired
	private AccountServiceProductRepo repository;

	/** Attribute that determine accountViewRepository. */
	@Autowired
	private AccountViewRepository accountViewRepository;

	/**
	 * Save or update.
	 *
	 * @param entity the entity
	 * @return the account service product
	 */
	public AccountServiceProduct saveOrUpdate(final AccountServiceProduct entity) {
		this.repository.save(entity);
		return entity;
	}

	/**
	 * Delete.
	 *
	 * @param account   the account
	 * @param idProduct the id product
	 */
	public void delete(final String account, final long idProduct) {
		this.repository.deleteAccount(account, idProduct);
	}

	/**
	 * Validate.
	 *
	 * @param account   the account
	 * @param idProduct the id product
	 * @param parameter the parameter
	 * @return the account service product
	 */
	public AccountServiceProduct validate(final String account, final long idProduct, final long parameter) {
		return this.repository.validate(account, idProduct, parameter);
	}

	/**
	 * Validate.
	 *
	 * @param account   the account
	 * @param idProduct the id product
	 * @return the account service product
	 */
	public List<AccountServiceProduct> validate(final String account, final long idProduct) {
		return this.repository.validate(account, idProduct);
	}

	/**
	 * Gets the list.
	 *
	 * @param account   the account
	 * @param idProduct the id product
	 * @return the list
	 */
	public List<AccountView> getList(final String account, final long idProduct) {
		return this.accountViewRepository.getList(account, idProduct);
	}

	/**
	 * List byproduct.
	 *
	 * @param idProduct the id product
	 * @return the list
	 */
	public List<AccountServiceProduct> listByproduct(final long idProduct) {
		return this.repository.listByproduct(idProduct);
	}
	
	/**
	 * Gets the list Account With Products.
	 * @return the list
	 */
	public List<AccountView> getAccountWithProducts() {
		return this.accountViewRepository.getAccountWithProducts();
	}

}
