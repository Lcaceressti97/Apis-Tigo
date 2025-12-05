/**
 * 
 */
package hn.com.tigo.balance.api.util;

import java.util.List;

import com.google.gson.annotations.SerializedName;
import hn.com.tigo.balance.api.dto.ErrorDTO;


public class GeneralResponse {

	@SerializedName("uti")
	private String uti;

	@SerializedName("status")
	private String status;

	@SerializedName("code")
	private String code;

	@SerializedName("message")
	private String message;
	
	@SerializedName("errors")
	private List<ErrorDTO> errors;

	public String getUti() {
		return uti;
	}

	public void setUti(String uti) {
		this.uti = uti;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<ErrorDTO> getErrors() {
		return errors;
	}

	public void setErrors(List<ErrorDTO> errors) {
		this.errors = errors;
	}

}
