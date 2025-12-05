package hn.tigo.com.ecofactura.dto;

import java.util.Date;
import io.swagger.annotations.ApiModelProperty;

/**
 * ListenerDistFileModel.
 * class that defines the parameters of the LIST_DIST_FILE table
 * @author Leonardo Vijil <mailto:lvijil@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 11-20-2019 10:16:06 AM 2019
 */
public class ListenerDistFileDTO extends DTO{
	@ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "5")
	/** Attribute that determine id. */
	private long id; // DB: NUMBER
	
	@ApiModelProperty(value = "Attribute that determine idProcessFile", dataType = "Number", allowableValues = "Number values available", example = "5")
	/** Attribute that determine idProcessFile. */
	private long idProcessFile; // DB: NUMBER
	
	@ApiModelProperty(value = "Attribute that determine idDist", dataType = "Number", allowableValues = "Number values available", example = "5")
	/** Attribute that determine idDist. */
	private long idDist; // DB: NUMBER
	
	@ApiModelProperty(value = "Attribute that determine dateInit", dataType = "Date", allowableValues = "Dates values available", example = "10-10-10")
	/** Attribute that determine dateInit. */
	private Date dateInit; // DB: DATE
	
	@ApiModelProperty(value = "Attribute that determine dateEnd", dataType = "Date", allowableValues = "Date values available", example = "10-10-10")
	/** Attribute that determine dateEnd. */
	private Date dateEnd; // DB: DATE

	@ApiModelProperty(value = "Attribute that determine path", dataType = "String", allowableValues = "String values available", example = "path/to/")
	/** Attribute that determine path. */
	private String path; // DB: VARCHAR2
	
	@ApiModelProperty(value = "Attribute that determine fileName", dataType = "String", allowableValues = "String values available", example = "filename.xml")
	/** Attribute that determine fileName. */
	private String fileName; // DB: VARCHAR2

	@ApiModelProperty(value = "Attribute that determine status", dataType = "Number", allowableValues = "Number values available", example = "5")
	/** Attribute that determine status. */
	private long status; // DB: NUMBER
	
	@ApiModelProperty(value = "Attribute that determine error", dataType = "String", allowableValues = "String values available", example = "any error")
	/** Attribute that determine error. */
	private String error; // DB: VARCHAR2

	@ApiModelProperty(value = "Attribute that determine createdDate", dataType = "Date", allowableValues = "Date values available", example = "5-10-10")
	/** Attribute that determine createdDate. */
	private Date createdDate; // DB: DATE
	
	@ApiModelProperty(value = "Attribute that determine processDate", dataType = "Date", allowableValues = "Date values available", example = "5-10-10")
	/** Attribute that determine processDate. */
	private Date processDate; // DB: DATE
	
	@ApiModelProperty(value = "Attribute that determine xml", dataType = "String", allowableValues = "String values available", example = "xml")
	/** Attribute that determine xml. */
	private String xml; // DB: VARCHAR2
	
	@ApiModelProperty(value = "Attribute that determine requestVoucher", dataType = "String", allowableValues = "String values available", example = "voucher1")
	/** Attribute that determine requestVoucher. */
	private String requestVoucher; // DB: VARCHAR2
	
	@ApiModelProperty(value = "Attribute that determine subTotal", dataType = "String", allowableValues = "String values available", example = "40")
    /** Attribute that determine subTotal. */
	private String subTotal; // DB: VARCHAR2
	
	@ApiModelProperty(value = "Attribute that determine total", dataType = "String", allowableValues = "String values available", example = "40")
    /** Attribute that determine total. */
	private String total; // DB: VARCHAR2

        private String notifyJson;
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

        public final String getNotifyJson() {
            return notifyJson;
	}

	public final void setNotifyJson(String notifyJson) {
            this.notifyJson = notifyJson;
	}
}
