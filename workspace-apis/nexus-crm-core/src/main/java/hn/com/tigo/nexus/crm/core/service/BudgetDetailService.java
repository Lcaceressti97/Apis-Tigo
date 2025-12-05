package hn.com.tigo.nexus.crm.core.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import hn.com.tigo.nexus.crm.core.model.DetallePresupuesto;
import hn.com.tigo.nexus.crm.core.repository.BudgetDetailRepository;

/**
 * BudgetDetailService.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-10-2019 03:11:18 PM 2019
 */
@Service
@Transactional
public class BudgetDetailService {

	/** Attribute that determine repository. */
	@Autowired
	private BudgetDetailRepository repository;

	/**
	 * Save or update.
	 *
	 * @param detallePresupuesto the detalle presupuesto
	 * @return the detalle presupuesto
	 */
	public DetallePresupuesto saveOrUpdate(final DetallePresupuesto detallePresupuesto) {
		this.repository.save(detallePresupuesto);
		return detallePresupuesto;
	}
	
	/**
	 * Delete details by id's
	 * @param idclient
	 * @param account
	 */
	public void delete(final String idclient, final String account) {
		this.repository.deleteByClientAccount(idclient, account);
	}

	/**
	 * Gets the budget detail assets.
	 *
	 * @param idclient the idclient
	 * @param account  the account
	 * @param init     the init
	 * @param end      the end
	 * @return the budget detail assets
	 */
	public List<DetallePresupuesto> getBudgetDetailAssets(final String idclient, final String account, final Date init,
			final Date end) {
		return this.repository.getBudgetDetailAssets(idclient, account, init, end);
	}

	/**
	 * Gets the budget detail assets.
	 *
	 * @param idclient the idclient
	 * @param account  the account
	 * @return the budget detail assets
	 */
	public List<DetallePresupuesto> getBudgetDetailAssets(final String idclient, final String account) {
		return this.repository.getBudgetDetailAssets(idclient, account);
	}

	/**
	 * Gets the budget detail assets by transaction.
	 *
	 * @param transaction the transaction
	 * @return the budget detail assets by transaction
	 */
	public List<DetallePresupuesto> getBudgetDetailAssetsByTransaction(final String transaction) {
		return this.repository.getBudgetDetailAssetsByTransaction(transaction);
	}

	/**
	 * Gets the by id.
	 *
	 * @param id the id
	 * @return the by id
	 */
	public DetallePresupuesto getById(Long id) {
		return this.repository.findById(id).orElse(null);
	}
}
