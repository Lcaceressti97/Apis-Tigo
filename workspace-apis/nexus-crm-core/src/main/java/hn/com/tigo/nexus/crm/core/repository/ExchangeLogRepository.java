package hn.com.tigo.nexus.crm.core.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import hn.com.tigo.nexus.crm.core.model.ExchangeAssetLog;

/**
 * ExchangeLogRepository.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see 
 * @since 03-31-2020 01:27:23 PM 2020
 */
@Repository
public interface ExchangeLogRepository extends CrudRepository<ExchangeAssetLog, Long> {

}
