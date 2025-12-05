package hn.com.tigo.ocep.entity;

import java.io.Serializable;
import java.util.Date;

import com.datastax.driver.mapping.annotations.Column;
import com.datastax.driver.mapping.annotations.Table;

import hn.com.tigo.cpe.cassandra.common.ConnectionManager;
import hn.com.tigo.cpe.cassandra.dao.EntityBase;
import hn.com.tigo.ocep.utils.CassandraConstants;

/**
 * This class has the attributes for the log_error_events table in the database.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 17/12/2021 09:31:44 AM 2018
 */
@Table(keyspace = CassandraConstants.KEY_SPACE, name = CassandraConstants.TABLE_LOG_ERROR_EVENTS)
public class LogErrorEventsEntity extends EntityBase<LogErrorEventsEntity> implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine id. */
	@Column(name = "id")
	private String id;

	/** Attribute that determine agent. */
	@Column(name = "agent")
	private String agent;

	/** Attribute that determine created. */
	@Column(name = "created")
	private Date created;
        
        /** Attribute that determine type. */
	@Column(name = "type")
	private int type;

	/** Attribute that determine transactionid. */
	@Column(name = "transactionid")
	private String transactionId;
        
        /** Attribute that determine error. */
	@Column(name = "error")
	private String error;

	/**
	 * Instantiates a new subscriber entity.
	 */
	public LogErrorEventsEntity() {
		super();
	}

	/**
	 * Instantiates a new subscriber entity.
	 *
	 * @param connectionManager
	 *            the connection manager
	 */
	public LogErrorEventsEntity(final ConnectionManager connectionManager) {
		super(connectionManager, LogErrorEventsEntity.class);
	}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAgent() {
        return agent;
    }

    public void setAgent(String agent) {
        this.agent = agent;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
