package hn.com.tigo.balance.api.modelresponse;

import java.util.List;

public class QueryBalanceResult {

	private List<AcctList> acctList;

	public void setAcctList(List<AcctList> acctList) {
		this.acctList = acctList;
	}

	public List<AcctList> getAcctList() {
		return this.acctList;
	}
}
