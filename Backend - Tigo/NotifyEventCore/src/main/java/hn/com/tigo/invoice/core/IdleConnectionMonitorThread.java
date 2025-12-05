package hn.com.tigo.invoice.core;

import java.util.concurrent.TimeUnit;

import org.apache.http.conn.HttpClientConnectionManager;

/**
 * IdleConnectionMonitorThread.
 *
 * @author Leonardo Vijil <mailto:lvijil@hithtech-corp.com />
 * @version 1.0.0
 * @since 04/02/2020 02:15:06 AM
 */
public class IdleConnectionMonitorThread extends Thread {

	/** The Constant WAIT_TIME. */
	private static final int WAIT_TIME = 5000;

	/** The Constant CLOSE_IDLE_TIME. */
	private static final int CLOSE_IDLE_TIME = 20;

	/** The conn mgr. */
	private final HttpClientConnectionManager _connMgr;

	/** The shutdown. */
	private volatile boolean shutdown;

	/**
	 * Instantiates a new idle connection monitor thread.
	 *
	 * @param connMgr
	 *            the conn mgr
	 */
	public IdleConnectionMonitorThread(final HttpClientConnectionManager connMgr) {
		super();
		_connMgr = connMgr;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Thread#run()
	 */
	@Override
	public void run() {
		try {
			while (!shutdown) {
				Thread.sleep(WAIT_TIME);
				_connMgr.closeExpiredConnections();
				_connMgr.closeIdleConnections(CLOSE_IDLE_TIME, TimeUnit.SECONDS);
			}
		} catch (InterruptedException ex) {
			
		}
	}

	/**
	 * Shutdown.
	 */
	public void shutdown() {
		shutdown = true;
		synchronized (this) {
			notifyAll();
		}
	}

}
