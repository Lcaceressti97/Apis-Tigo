package hn.com.tigo.invoice.dto;

import java.util.Date;

/**
 * ListenerDistFileModel.
 * class that defines the parameters of the LIST_DIST_FILE table
 * @author Leonardo Vijil <mailto:lvijil@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 11-20-2019 10:16:06 AM 2019
 */
public class ListenerDistFileDTO extends DTO{

	/** Attribute that determine id. */
	private long id; // DB: NUMBER
	
	/** Attribute that determine idProcessFile. */
	private long idProcessFile; // DB: NUMBER
	
	/** Attribute that determine idDist. */
	private long idDist; // DB: NUMBER
	
	/** Attribute that determine dateInit. */
	private Date dateInit; // DB: DATE
	
	/** Attribute that determine dateEnd. */
	private Date dateEnd; // DB: DATE

	/** Attribute that determine path. */
	private String path; // DB: VARCHAR2
	
	/** Attribute that determine fileName. */
	private String fileName; // DB: VARCHAR2

	/** Attribute that determine status. */
	private long status; // DB: NUMBER
	
	/** Attribute that determine error. */
	private String error; // DB: VARCHAR2

	/** Attribute that determine createdDate. */
	private Date createdDate; // DB: DATE
	
	/** Attribute that determine processDate. */
	private Date processDate; // DB: DATE
	
	/** Attribute that determine xml. */
	private String xml; // DB: VARCHAR2
	
        /** Attribute that determine requestVoucher. */
	private String requestVoucher; // DB: VARCHAR2
	
        /** Attribute that determine subTotal. */
	private String subTotal; // DB: VARCHAR2
	
        /** Attribute that determine total. */
	private String total; // DB: VARCHAR2

	/**
	 * Instantiates a new Listener Process File model.
	 */
	public ListenerDistFileDTO() {
	}

	/**
	 * @return the id
	 */
	public final long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public final void setId(long id) {
		this.id = id;
	}

	/**
	 * @return the idProcessFile
	 */
	public final long getIdProcessFile() {
		return idProcessFile;
	}

	/**
	 * @param idProcessFile the idProcessFile to set
	 */
	public final void setIdProcessFile(long idProcessFile) {
		this.idProcessFile = idProcessFile;
	}

	/**
	 * @return the idDist
	 */
	public final long getIdDist() {
		return idDist;
	}

	/**
	 * @param idDist the idDist to set
	 */
	public final void setIdDist(long idDist) {
		this.idDist = idDist;
	}

	/**
	 * @return the dateInit
	 */
	public final Date getDateInit() {
		return dateInit;
	}

	/**
	 * @param dateInit the dateInit to set
	 */
	public final void setDateInit(Date dateInit) {
		this.dateInit = dateInit;
	}

	/**
	 * @return the dateEnd
	 */
	public final Date getDateEnd() {
		return dateEnd;
	}

	/**
	 * @param dateEnd the dateEnd to set
	 */
	public final void setDateEnd(Date dateEnd) {
		this.dateEnd = dateEnd;
	}

	/**
	 * @return the path
	 */
	public final String getPath() {
		return path;
	}

	/**
	 * @param path the path to set
	 */
	public final void setPath(String path) {
		this.path = path;
	}

	/**
	 * @return the fileName
	 */
	public final String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName the fileName to set
	 */
	public final void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return the status
	 */
	public final long getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public final void setStatus(long status) {
		this.status = status;
	}

	/**
	 * @return the error
	 */
	public final String getError() {
		return error;
	}

	/**
	 * @param error the error to set
	 */
	public final void setError(String error) {
		this.error = error;
	}

	/**
	 * @return the createdDate
	 */
	public final Date getCreatedDate() {
		return createdDate;
	}

	/**
	 * @param createdDate the createdDate to set
	 */
	public final void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	/**
	 * @return the processDate
	 */
	public final Date getProcessDate() {
		return processDate;
	}

	/**
	 * @param processDate the processDate to set
	 */
	public final void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	/**
	 * @return the xml
	 */
	public final String getXml() {
		return xml;
	}

	/**
	 * @param xml the xml to set
	 */
	public final void setXml(String xml) {
		this.xml = xml;
	}

	/**
	 * @return the requestVoucher
	 */
	public final String getRequestVoucher() {
		return requestVoucher;
	}

	/**
	 * @param requestVoucher the requestVoucher to set
	 */
	public final void setRequestVoucher(String requestVoucher) {
		this.requestVoucher = requestVoucher;
	}

	/**
	 * @return the subTotal
	 */
	public final String getSubTotal() {
		return subTotal;
	}

	/**
	 * @param subTotal the subTotal to set
	 */
	public final void setSubTotal(String subTotal) {
		this.subTotal = subTotal;
	}

	/**
	 * @return the total
	 */
	public final String getTotal() {
		return total;
	}

	/**
	 * @param total the total to set
	 */
	public final void setTotal(String total) {
		this.total = total;
	}

}
