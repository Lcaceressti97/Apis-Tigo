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
public class UpdateListenerProcessFileExoDTO extends ListenerProcessFileExoDTO {
        
        @ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "202")
	/** Attribute that determine id. */
	private long id;
	
	@ApiModelProperty(hidden=true, value = "Attribute that determine dateInit", dataType = "Date", allowableValues = "Date values available", example = "10-01-21")
	/** Attribute that determine dateInit. */
	private Date dateInit;
	
	@ApiModelProperty(hidden=true, value = "Attribute that determine dateEnd", dataType = "Date", allowableValues = "Date values available", example = "15-5-10")
	/** Attribute that determine dateEnd. */
	private Date dateEnd;

	@ApiModelProperty(hidden=true,value = "Attribute that determine path", dataType = "String", allowableValues = "String values available", example = "/onip/bmbill_mount/bill_nfs/billgen/out/101/3/XML/1/")
	/** Attribute that determine path. */
	private String path;

	@ApiModelProperty(value = "Attribute that determine status", dataType = "Number", allowableValues = "Number values available", example = "3")
	/** Attribute that determine status. */
	private long status;

	@ApiModelProperty(hidden=true, value = "Attribute that determine nameStatus", dataType = "String", allowableValues = "String values available", example = "available")
        /** Attribute that determine name_status. */
	private String nameStatus;

	@ApiModelProperty(hidden=true,value = "Attribute that determine createdDate", dataType = "Date", allowableValues = "Date values available", example = "10-10-10")    
	/** Attribute that determine createdDate. */
	private Date createdDate;
	
	@ApiModelProperty(hidden=true,value = "Attribute that determine processDate", dataType = "Date", allowableValues = "Date values available", example = "04/02/1990 12:00:00")
	/** Attribute that determine processDate. */
	private Date processDate;
	
	@ApiModelProperty(hidden=true,value = "Attribute that determine cycle", dataType = "String", allowableValues = "String values available", example = "20210116")
	private String cycle;
	
	@ApiModelProperty(hidden=true,value = "Attribute that determine company", dataType = "String", allowableValues = "String values available", example = "1")
	private String company;
	
	@ApiModelProperty(hidden=true,value = "Attribute that determine recurrent", dataType = "Number", allowableValues = "Number values available", example = "recurrent")
	private long recurrent;
	
	@ApiModelProperty(hidden=true,value = "Attribute that determine notifyJson", dataType = "String", allowableValues = "String values available", example = "{a:1}")
	private String notifyJson;
	
	@ApiModelProperty(hidden=true,value = "Attribute that determine countFiles", dataType = "Number", allowableValues = "Number values available", example = "10")
	private long countFiles;

	@ApiModelProperty(hidden=true,value = "Attribute that determine automaticProcess", dataType = "Number", allowableValues = "Number values available", example = "5")    
        private long automaticProcess;
        
        private String createdBy;
        
}
