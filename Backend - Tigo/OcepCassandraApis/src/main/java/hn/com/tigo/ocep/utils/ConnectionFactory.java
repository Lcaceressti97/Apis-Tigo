package hn.com.tigo.ocep.utils;

import com.datastax.driver.core.PreparedStatement;
import com.datastax.driver.core.Row;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.cpe.cassandra.common.Configuration;
import hn.com.tigo.cpe.cassandra.common.ConnectionManager;
import hn.com.tigo.cpe.cassandra.core.CassandraSession;

/**
 * ConnectionFactory class has connection methods and attributes with cassandra
 * database.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 20/06/2018 11:34:55 AM 2018
 */
public final class ConnectionFactory {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(ConnectionFactory.class);

	/** Attribute that determine a Constant of PATH. */
	private static final String PATH = "./properties/configuration/ms.json";

	/** Attribute that determine con. */
	private static ConnectionManager connectionManager;

	/** The statement get promotions. */
	private static PreparedStatement insertLogErrorEvents;

	static {
		try {
			ConnectionFactory.getConection();
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalArgumentException(e);
		}
	}

	/**
	 * Instantiates a new connection factory.
	 */
	private ConnectionFactory() {
	}

	/**
	 * Gets the conection.
	 *
	 * @return the conection
	 * @throws AdapterException the adapter exception
	 */
	public static void getConection() {
		try {
			String[] hosts = new String[2];
			hosts[0] = "192.168.140.161";
			hosts[1] = "192.168.140.162";
			String[] key = new String[1];
			key[0] = "ocep_event";
			final Configuration response = new Configuration("ocep", 2000, 100, 200, 200, 1000, 4, 4, 2, 4, 32768, 2000,
					hosts, "PD9vHpThdZ4abNwF+S+MUw==", "u3LwDMVYfnjFGwqHzr4ZdA==", 9042, "dc1", 2, key);
			if (ConnectionFactory.connectionManager != null) {
                            CassandraSession.getInstance().reset(response, CassandraConstants.KEY_SPACE);
			}
			ConnectionFactory.connectionManager = CassandraSession.getInstance().getConnectionManager(response,
					CassandraConstants.KEY_SPACE);
			ConnectionFactory.insertLogErrorEvents = ConnectionFactory.connectionManager.getSession().prepare(
                            "SELECT id, agent, created, error, transactionid, type FROM ocep_event.log_error_events WHERE agent=? AND created >= ? and created <=? ALLOW FILTERING;"
                        );
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			e.printStackTrace();
		}
	}

	/**
	 * Gets the connection manager.
	 *
	 * @return the connection manager
	 */
	public static ConnectionManager getConnectionManager() {
		return connectionManager;
	}

	public static PreparedStatement getInsertLogErrorEvents() {
		return insertLogErrorEvents;
	}
}
