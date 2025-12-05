package hn.com.tigo.invoice.dto;

import java.util.Date;
import io.swagger.annotations.ApiModelProperty;

/**
 * ListenerProcessFileExoDTO.
 * class that defines the parameters of the LIST_PROCESS_FILE_EXO table
 * @author Leonardo Vijil <mailto:lvijil@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 02-23-2021 10:16:06 AM 2021
 */
public class ListenerProcessFileExoDTO extends DTO {

	@ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "202")
	/** Attribute that determine id. */
	private long id;
	
	@ApiModelProperty(hidden = true,value = "Attribute that determine dateInit", dataType = "Date", allowableValues = "Date values available", example = "10-01-21")
	/** Attribute that determine dateInit. */
	private String dateInit;
	
	@ApiModelProperty(hidden = true,value = "Attribute that determine dateEnd", dataType = "Date", allowableValues = "Date values available", example = "15-5-10")
	/** Attribute that determine dateEnd. */
	private String dateEnd;

	@ApiModelProperty(value = "Attribute that determine path", dataType = "String", allowableValues = "String values available", example = "/onip/bmbill_mount/bill_nfs/billgen/out/101/3/XML/1/")
	/** Attribute that determine path. */
	private String path;

	@ApiModelProperty(value = "Attribute that determine status", dataType = "Number", allowableValues = "Number values available", example = "3")
	/** Attribute that determine status. */
	private long status;

	@ApiModelProperty(hidden = true,value = "Attribute that determine nameStatus", dataType = "String", allowableValues = "String values available", example = "available")
        /** Attribute that determine name_status. */
	private String nameStatus;

	@ApiModelProperty(value = "Attribute that determine createdDate", dataType = "Date", allowableValues = "Date values available", example = "10-10-10")    
	/** Attribute that determine createdDate. */
	private Date createdDate;
	
	@ApiModelProperty(value = "Attribute that determine processDate", dataType = "Date", allowableValues = "Date values available", example = "04/02/1990 12:00:00")
	/** Attribute that determine processDate. */
	private Date processDate;
	
	@ApiModelProperty(value = "Attribute that determine cycle", dataType = "String", allowableValues = "String values available", example = "20210116")
	private String cycle;
	
	@ApiModelProperty(value = "Attribute that determine company", dataType = "String", allowableValues = "String values available", example = "1")
	private String company;
	
	@ApiModelProperty(value = "Attribute that determine recurrent", dataType = "Number", allowableValues = "Number values available", example = "recurrent")
	private long recurrent;
	
	@ApiModelProperty(hidden = true,value = "Attribute that determine notifyJson", dataType = "String", allowableValues = "String values available", example = "{a:1}")
	private String notifyJson;
	
	@ApiModelProperty(value = "Attribute that determine countFiles", dataType = "Number", allowableValues = "Number values available", example = "10")
	private long countFiles;

	@ApiModelProperty(value = "Attribute that determine automaticProcess", dataType = "Number", allowableValues = "Number values available", example = "5")    
        private long automaticProcess;
        
        private long idCompany;
        
        private String createdBy;

	/**
	 * Instantiates a new Listener Process File model.
	 */
	public ListenerProcessFileExoDTO() {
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

    public String getDateInit() {
        return dateInit;
    }

    public void setDateInit(String dateInit) {
        this.dateInit = dateInit;
    }

    public String getDateEnd() {
        return dateEnd;
    }

    public void setDateEnd(String dateEnd) {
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
	 * @return the cycle
	 */
	public final String getCycle() {
		return cycle;
	}

	/**
	 * @param cycle the cycle to set
	 */
	public final void setCycle(String cycle) {
		this.cycle = cycle;
	}

	/**
	 * @return the company
	 */
	public final String getCompany() {
		return company;
	}

	/**
	 * @param company the company to set
	 */
	public final void setCompany(String company) {
		this.company = company;
	}

	/**
	 * @return the recurrent
	 */
	public final long getRecurrent() {
		return recurrent;
	}

	/**
	 * @param recurrent the recurrent to set
	 */
	public final void setRecurrent(long recurrent) {
		this.recurrent = recurrent;
	}

	/**
	 * @return the notifyJson
	 */
	public final String getNotifyJson() {
		return notifyJson;
	}

	/**
	 * @param notifyJson the notifyJson to set
	 */
	public final void setNotifyJson(String notifyJson) {
		this.notifyJson = notifyJson;
	}

	/**
	 * @return the countFiles
	 */
	public final long getCountFiles() {
		return countFiles;
	}

	/**
	 * @param countFiles the countFiles to set
	 */
	public final void setCountFiles(long countFiles) {
		this.countFiles = countFiles;
	}

    public String getNameStatus() {
        return nameStatus;
    }

    public void setNameStatus(String nameStatus) {
        this.nameStatus = nameStatus;
    }

    public long getAutomaticProcess() {
        return automaticProcess;
    }

    public void setAutomaticProcess(long automaticProcess) {
        this.automaticProcess = automaticProcess;
    }

    public long getIdCompany() {
        return idCompany;
    }

    public void setIdCompany(long idCompany) {
        this.idCompany = idCompany;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
}
