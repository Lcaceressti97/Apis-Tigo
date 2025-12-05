package hn.com.tigo.nexus.crm.core.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import hn.com.tigo.nexus.crm.core.model.PresupuestoGlobalLog;
import hn.com.tigo.nexus.crm.core.repository.BudgetLogRepository;

/**
 * BudgetLogService.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 10-10-2019 03:08:01 PM 2019
 */
@Service
@Transactional
public class BudgetLogService {

	/** Attribute that determine repository. */
	@Autowired
	private BudgetLogRepository repository;

	/**
	 * Save or update.
	 *
	 * @param presupuestoGlobalLog the presupuesto global log
	 */
	public void saveOrUpdate(final PresupuestoGlobalLog presupuestoGlobalLog) {
		this.repository.save(presupuestoGlobalLog);
	}

	/**
	 * Gets the budget detail.
	 *
	 * @param idclient the idclient
	 * @param account  the account
	 * @return the budget detail
	 */
	public List<PresupuestoGlobalLog> getBudgetDetail(final String idclient, final String account) {
		return this.repository.getBudgetDetail(idclient, account);
	}

}
