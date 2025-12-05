package hn.com.tigo.balance.api.modelresponse;

public class CreditAmountInfo {

	private long creditInstID;

	private String limitClass;

	private long amount;

	private String effectiveTime;

	private String expireTime;

	public void setCreditInstID(int creditInstID) {
		this.creditInstID = creditInstID;
	}

	public long getCreditInstID() {
		return this.creditInstID;
	}

	public void setLimitClass(String limitClass) {
		this.limitClass = limitClass;
	}

	public String getLimitClass() {
		return this.limitClass;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public long getAmount() {
		return this.amount;
	}

	public void setEffectiveTime(String effectiveTime) {
		this.effectiveTime = effectiveTime;
	}

	public String getEffectiveTime() {
		return this.effectiveTime;
	}

	public void setExpireTime(String expireTime) {
		this.expireTime = expireTime;
	}

	public String getExpireTime() {
		return this.expireTime;
	}
}
