package hn.com.tigo.nexus.crm.core.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import hn.com.tigo.nexus.crm.core.model.ExchangeAssetLog;
import hn.com.tigo.nexus.crm.core.repository.ExchangeLogRepository;

/**
 * ExchangeAssetService.
 *
 * @author Gary Gonzalez Zepeda <mailto:gary.gonzalez@tigo.com.hn />
 * @version 1.0.0
 * @see
 * @since 03-31-2020 01:29:51 PM 2020
 */
@Service
@Transactional
public class ExchangeAssetService {

	/** Attribute that determine repository. */
	@Autowired
	private ExchangeLogRepository repository;

	/**
	 * List all.
	 *
	 * @return the list
	 */
	public List<ExchangeAssetLog> listAll() {
		final List<ExchangeAssetLog> assets = new ArrayList<>();
		this.repository.findAll().forEach(assets::add);
		return assets;
	}

	/**
	 * Save or update.
	 *
	 * @param asset the asset
	 * @return the exchange asset log
	 */
	public ExchangeAssetLog saveOrUpdate(ExchangeAssetLog asset) {
		this.repository.save(asset);
		return asset;
	}

}
