package hn.com.tigo.nexus.crm.core.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import hn.com.tigo.nexus.crm.core.model.ExchangeNumberLog;
import hn.com.tigo.nexus.crm.core.repository.ExchangeNumberRepository;

/**
 * ExchangeNumberService.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 06-08-2020 10:52:56 AM 2020
 */
@Service
@Transactional
public class ExchangeNumberService {

	/** Attribute that determine repository. */
	@Autowired
	private ExchangeNumberRepository repository;

	/**
	 * Gets the exchange numbers.
	 *
	 * @param msisdnA the msisdn A
	 * @param msisdnb the msisdnb
	 * @param dateA   the date A
	 * @param dateB   the date B
	 * @return the exchange numbers
	 */
	public List<ExchangeNumberLog> getExchangeNumbers(final String msisdnA, final String msisdnb, final Date dateA,
			final Date dateB) {
		return this.repository.getExchangeNumbers(msisdnA, msisdnb, dateA, dateB);
	}

	/**
	 * Gets the exchange numbers.
	 *
	 * @param msisdnA the msisdn A
	 * @return the exchange numbers
	 */
	public List<ExchangeNumberLog> getExchangeNumbers(final String msisdnA) {
		return this.repository.getExchangeNumbers(msisdnA);
	}

	/**
	 * Gets the exchange numbers.
	 *
	 * @param msisdnA the msisdn A
	 * @param msisdnb the msisdnb
	 * @return the exchange numbers
	 */
	public List<ExchangeNumberLog> getExchangeNumbers(final String msisdnA, final String msisdnb) {
		return this.repository.getExchangeNumbers(msisdnA, msisdnb);
	}

	/**
	 * Gets the exchange numbers.
	 *
	 * @param msisdnA the msisdn A
	 * @param dateA the date A
	 * @param dateB the date B
	 * @return the exchange numbers
	 */
	public List<ExchangeNumberLog> getExchangeNumbers(final String msisdnA, final Date dateA, final Date dateB) {
		return this.repository.getExchangeNumbers(msisdnA, dateA, dateB);
	}

	/**
	 * Save or update.
	 *
	 * @param number the number
	 * @return the exchange number log
	 */
	public ExchangeNumberLog saveOrUpdate(ExchangeNumberLog number) {
		this.repository.save(number);
		return number;
	}

}
