package hn.com.tigo.ussd.api.modelrequest;

public class RequestOrder {

	private long shortCode;
	private String subscriberId;
	private String type;

	public long getShortCode() {
		return shortCode;
	}

	public void setShortCode(long shortCode) {
		this.shortCode = shortCode;
	}

	public String getSubscriberId() {
		return subscriberId;
	}

	public void setSubscriberId(String subscriberId) {
		this.subscriberId = subscriberId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

}
