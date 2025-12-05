/**
 * 
 */
package hn.com.tigo.balance.api.util;

public class GeneralException extends Exception {

	private static final long serialVersionUID = 1L;

	private final String codeStatus;

	private final String codeHttp;

	private final String statusData;

	private final String codeData;

	private final String descriptionData;

	public GeneralException(String codeStatus, String codeHttp, String statusData, String codeData,
			String descriptionData, String message, Throwable cause) {
		super(message, cause);
		this.codeStatus = codeStatus;
		this.codeHttp = codeHttp;
		this.statusData = statusData;
		this.codeData = codeData;
		this.descriptionData = descriptionData;

	}

	public GeneralException(String codeStatus, String codeHttp, String statusData, String codeData,
			String descriptionData, String message) {
		super(message);
		this.codeStatus = codeStatus;
		this.codeHttp = codeHttp;
		this.statusData = statusData;
		this.codeData = codeData;
		this.descriptionData = descriptionData;
	}

	public final String getCodeStatus() {
		return codeStatus;
	}

	public final String getCodeHttp() {
		return codeHttp;
	}

	public final String getStatusData() {
		return statusData;
	}

	public String getCodeData() {
		return codeData;
	}

	public String getDescriptionData() {
		return descriptionData;
	}

}
