/**
 * 
 */
package hn.com.tigo.nexus.crm.core.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import hn.com.tigo.nexus.crm.core.model.BlackListManagement;
import hn.com.tigo.nexus.crm.core.repository.BlackListManagementRepo;

/**
 * BlackListManagementService.
 *
 * @author Rene Orelana <mailto:rorellana@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 2019-12-11
 */
@Service
@Transactional
public class BlackListManagementService {

	/** Attribute that determine repository. */
	@Autowired
	private BlackListManagementRepo repository;

	/**
	 * Save or update.
	 *
	 * @param entity the entity
	 * @return the account service product
	 */
	public BlackListManagement saveOrUpdate(final BlackListManagement entity) {
		this.repository.save(entity);
		return entity;
	}

	/**
	 * List by id .
	 *
	 * @param id the id
	 * @return the list
	 */
	public BlackListManagement listById(final long id) {
		return this.repository.findById(id).orElse(null);
	}

	/**
	 * List by account_services.
	 *
	 * @param account the account
	 * @return the list
	 */
	public List<BlackListManagement> listByAccountService(final String account) {
		return this.repository.listByAccountServices(account);
	}

	/**
	 * List by account_billing.
	 *
	 * @param account the account
	 * @return the list
	 */
	public List<BlackListManagement> listByAccountBilling(final String account) {
		return this.repository.listByAccountBilling(account);
	}

	/**
	 * List All.
	 * 
	 * @return the list
	 */
	public List<BlackListManagement> listAll() {
		final List<BlackListManagement> list = new ArrayList<>();
		this.repository.findAll().forEach(list::add);
		return list;
	}

	/**
	 * List by serie.
	 *
	 * @param serie the serie
	 * @return the list
	 */
	public List<BlackListManagement> listBySerie(final String serie) {
		return this.repository.listBySerie(serie);
	}

}
