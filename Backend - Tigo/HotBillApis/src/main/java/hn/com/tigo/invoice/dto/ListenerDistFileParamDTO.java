
package hn.com.tigo.invoice.dto;
import io.swagger.annotations.ApiModelProperty;
/**
 * Class ListenerDistFileParamDTO.
 * class that defines the parameters of the LIST_DIST_FILE table
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class ListenerDistFileParamDTO extends DTO{
    @ApiModelProperty(value = "Attribute that determine id", dataType = "Number", allowableValues = "Number values available", example = "5")
    /** Attribute that determine id. */
    private long id; // DB: NUMBER 
    
    @ApiModelProperty(value = "Attribute that determine idProceso", dataType = "Number", allowableValues = "Number values available", example = "5")
    /** Attribute that determine idProceso. */
    private long idProceso; // DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine hilo", dataType = "String", allowableValues = "String values available", example = "hilo")
    /** Attribute that determine hilo. */
    private String hilo; // DB: NUMBER
    
    @ApiModelProperty(value = "Attribute that determine dateInit", dataType = "String", allowableValues = "String values available", example = "10-10-10")
    /** Attribute that determine dateInit. */
    private String dateInit; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine dateEnd", dataType = "String", allowableValues = "String values available", example = "10-10-10")
    /** Attribute that determine dateEnd. */
    private String dateEnd; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine fileName", dataType = "String", allowableValues = "String values available", example = "file.xml")
    /** Attribute that determine fileName. */
    private String fileName; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine status", dataType = "String", allowableValues = "String values available", example = "status")
    /** Attribute that determine status. */
    private String status; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine error", dataType = "String", allowableValues = "String values available", example = "error")
    /** Attribute that determine error. */
    private String error; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine custCod", dataType = "String", allowableValues = "String values available", example = "code10")
    /** Attribute that determine custCod. */
    private String custCod; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine suscriptor", dataType = "String", allowableValues = "String values available", example = "5")
    /** Attribute that determine suscriptor. */
    private String suscriptor; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine xml", dataType = "String", allowableValues = "String values available", example = "xml")
    /** Attribute that determine xml. */
    private String xml; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine path", dataType = "String", allowableValues = "String values available", example = "path/to")
    /** Attribute that determine path. */
    private String path; // DB: VARCHAR2
    
    @ApiModelProperty(value = "Attribute that determine cycle", dataType = "String", allowableValues = "String values available", example = "65")
    /** Attribute that determine cycle. */
    private String cycle; // DB: VARCHAR2

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getIdProceso() {
        return idProceso;
    }

    public void setIdProceso(long idProceso) {
        this.idProceso = idProceso;
    }

    public String getHilo() {
        return hilo;
    }

    public void setHilo(String hilo) {
        this.hilo = hilo;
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

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getCustCod() {
        return custCod;
    }

    public void setCustCod(String custCod) {
        this.custCod = custCod;
    }

    public String getSuscriptor() {
        return suscriptor;
    }

    public void setSuscriptor(String suscriptor) {
        this.suscriptor = suscriptor;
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

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }
 
}
