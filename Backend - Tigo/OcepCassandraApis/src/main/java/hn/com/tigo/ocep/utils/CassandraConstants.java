package hn.com.tigo.ocep.utils;

/**
 * This class registers all the necessary constants for the execution of the Ocep process.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 17/12/2021 09:31:44 AM 2018
 */
public final class CassandraConstants {

	/** Attribute that determine a Constant of KEY_SPACE. */
	public static final String KEY_SPACE = "ocep_event";

	/** Attribute that determine a Constant of TABLE. */
	public static final String TABLE_LOG_ERROR_EVENTS = "log_error_events";
	
	/**
	 * Instantiates a new master status constants.
	 */
	private CassandraConstants() {
	}

}
