package hn.com.tigo.nexus.crm.core.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import hn.com.tigo.nexus.crm.core.model.PresupuestoGlobal;
import hn.com.tigo.nexus.crm.core.model.PresupuestoGlobalHist;
import hn.com.tigo.nexus.crm.core.repository.GlobalBudgetRepository;
import hn.com.tigo.nexus.crm.core.repository.PresupuestoGlobalHistRepo;

/**
 * GlobalBudgetService.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-10-2019 03:05:18 PM 2019
 */
@Service
@Transactional
public class GlobalBudgetService {

	/** Attribute that determine repository. */
	@Autowired
	private GlobalBudgetRepository repository;

	/** Attribute that determine the repoHistory. */
	@Autowired
	private PresupuestoGlobalHistRepo repoHistory;

	/**
	 * Save or update.
	 *
	 * @param presupuestoGlobal the presupuesto global
	 * @return the presupuesto global
	 */
	public PresupuestoGlobal saveOrUpdate(final PresupuestoGlobal presupuestoGlobal) {
		this.repository.save(presupuestoGlobal);
		return presupuestoGlobal;
	}

	/**
	 * Delete global budget.
	 *
	 * @param idclient the idclient
	 * @param account  the account
	 */
	public void deleteGlobalBudget(final String idclient, final String account) {
		this.repository.deleteByClientAccount(idclient, account);
	}

	/**
	 * Gets the budget by id client.
	 *
	 * @param idclient the idclient
	 * @return the budget by id client
	 */
	public List<PresupuestoGlobal> getBudgetByIdClient(final String idclient) {
		return this.repository.getBudgetByIdClient(idclient);
	}

	/**
	 * Validate budget.
	 *
	 * @param idclient the idclient
	 * @param account  the account
	 * @return the presupuesto global
	 */
	public PresupuestoGlobal validateBudget(final String idclient, final String account) {
		return this.repository.validateBudget(idclient, account);
	}

	/**
	 * Return global budget history by idcliente.
	 *
	 * @param idclient the idclient
	 * @return the global history
	 */
	public List<PresupuestoGlobalHist> getGlobalHistory(final String idclient) {
		return this.repoHistory.getHistoryByClient(idclient);
	}

	/**
	 * Insert all hist global budget.
	 *
	 * @param list the list
	 * @return the iterable
	 */
	public Iterable<PresupuestoGlobalHist> insertAllHistory(final List<PresupuestoGlobalHist> list) {
		return this.repoHistory.saveAll(list);
	}

	/**
	 * Insert hist global budget.
	 *
	 * @param hist the hist
	 * @return the presupuesto global hist
	 */
	public PresupuestoGlobalHist insertHistory(final PresupuestoGlobalHist hist) {
		return this.repoHistory.save(hist);
	}

}
