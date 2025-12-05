package hn.com.tigo.nexus.crm.core.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.ExchangeNumberLog;

/**
 * ExchangeNumberRepository.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 06-08-2020 10:45:33 AM 2020
 */
@Repository
public interface ExchangeNumberRepository extends CrudRepository<ExchangeNumberLog, Long> {

	/**
	 * Gets the exchange numbers.
	 *
	 * @param msisdnA the msisdn A
	 * @return the exchange numbers
	 */
	@Query(value = "SELECT * FROM EXCHANGE_NUMBER_LOG WHERE MSISDN_A = :msisdnA", nativeQuery = true)
	List<ExchangeNumberLog> getExchangeNumbers(@Param("msisdnA") String msisdnA);

	/**
	 * Gets the exchange numbers.
	 *
	 * @param msisdnA the msisdn A
	 * @param msisdnb the msisdnb
	 * @return the exchange numbers
	 */
	@Query(value = "SELECT * FROM EXCHANGE_NUMBER_LOG WHERE MSISDN_A = :msisdnA AND MSISDN_b = :msisdnb", nativeQuery = true)
	List<ExchangeNumberLog> getExchangeNumbers(@Param("msisdnA") String msisdnA, @Param("msisdnb") String msisdnb);

	/**
	 * Gets the exchange numbers.
	 *
	 * @param msisdnA the msisdn A
	 * @param dateA   the date A
	 * @param dateB   the date B
	 * @return the exchange numbers
	 */
	@Query(value = "SELECT * FROM EXCHANGE_NUMBER_LOG WHERE MSISDN_A = :msisdnA AND (EXECUTION_DATE BETWEEN :dateA AND :dateB)", nativeQuery = true)
	List<ExchangeNumberLog> getExchangeNumbers(@Param("msisdnA") String msisdnA, @Param("dateA") Date dateA,
			@Param("dateB") Date dateB);

	/**
	 * Gets the exchange numbers.
	 *
	 * @param msisdnA the msisdn A
	 * @param msisdnb the msisdnb
	 * @param dateA   the date A
	 * @param dateB   the date B
	 * @return the exchange numbers
	 */
	@Query(value = "SELECT * FROM EXCHANGE_NUMBER_LOG WHERE MSISDN_A = :msisdnA AND MSISDN_b = :msisdnb AND (EXECUTION_DATE BETWEEN :dateA AND :dateB)", nativeQuery = true)
	List<ExchangeNumberLog> getExchangeNumbers(@Param("msisdnA") String msisdnA, @Param("msisdnb") String msisdnb,
			@Param("dateA") Date dateA, @Param("dateB") Date dateB);

}
