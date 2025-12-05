package hn.com.tigo.balance.api.modelresponse;

public class BalanceDetail {

	private long balanceInstanceID;

	private long amount;

	private long initialAmount;

	private String effectiveTime;

	private String expireTime;

	public void setBalanceInstanceID(int balanceInstanceID) {
		this.balanceInstanceID = balanceInstanceID;
	}

	public long getBalanceInstanceID() {
		return this.balanceInstanceID;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public long getAmount() {
		return this.amount;
	}

	public void setInitialAmount(int initialAmount) {
		this.initialAmount = initialAmount;
	}

	public long getInitialAmount() {
		return this.initialAmount;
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
