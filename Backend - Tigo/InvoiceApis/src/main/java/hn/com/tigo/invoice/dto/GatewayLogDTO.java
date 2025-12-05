package hn.com.tigo.invoice.dto;

public class GatewayLogDTO extends DTO{

/**
 * Class ConfigAccountModel.
 * Class that defines the ConfigAccountModel model
 */
    /*
    REQUEST_IP,
    CHANNEL,
    EXT_TRANSACTION_ID,
    COMMENTS,
    REQUEST_DATE_TIME,
    RESPONSE_CODE,
    RESPONSE_MESSAGE,
    RESPONSE_DATE_TIME,
    ADDITIONAL_INFO,
    REQUEST_USER,
    TRANSACTION_ID,
    LOGDATE,
    HOST_IP,
    LOGDATE_1,
    DETAIL_ID,
    TRANSACTION_ID_1,
    SUBSCRIBER_ID,
    PRODUCT_ID,
    QUANTITY,
    ORDER_TYPE,
    DETAIL_RESP_CODE,
    DETAIL_RESP_DESC,
    ADDITIONAL_INFO_1,
    */
    private String requestIp;
    private String channel;
    private String extTransactionId;
    private String comments;
    private String requestDateTime;
    private String responseCode;
    private String responseMessage;
    private String responseDateTime;
    private String additionalInfo;
    private String requestUser;
    private String transactionId;
    private String logdate;
    private String hostIp;
    private String logdate1;
    private String detailId;
    private String transactionId1;
    private String subscriberId;
    private String productId;
    private String quantity;
    private String orderType;
    private String detailRespCode;
    private String detailRespDesc;
    private String additionalInfo1;

    public String getRequestIp() {
        return requestIp;
    }

    public void setRequestIp(String requestIp) {
        this.requestIp = requestIp;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getExtTransactionId() {
        return extTransactionId;
    }

    public void setExtTransactionId(String extTransactionId) {
        this.extTransactionId = extTransactionId;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getRequestDateTime() {
        return requestDateTime;
    }

    public void setRequestDateTime(String requestDateTime) {
        this.requestDateTime = requestDateTime;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public String getResponseDateTime() {
        return responseDateTime;
    }

    public void setResponseDateTime(String responseDateTime) {
        this.responseDateTime = responseDateTime;
    }

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
    }

    public String getRequestUser() {
        return requestUser;
    }

    public void setRequestUser(String requestUser) {
        this.requestUser = requestUser;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getLogdate() {
        return logdate;
    }

    public void setLogdate(String logdate) {
        this.logdate = logdate;
    }

    public String getHostIp() {
        return hostIp;
    }

    public void setHostIp(String hostIp) {
        this.hostIp = hostIp;
    }

    public String getLogdate1() {
        return logdate1;
    }

    public void setLogdate1(String logdate1) {
        this.logdate1 = logdate1;
    }

    public String getDetailId() {
        return detailId;
    }

    public void setDetailId(String detailId) {
        this.detailId = detailId;
    }

    public String getTransactionId1() {
        return transactionId1;
    }

    public void setTransactionId1(String transactionId1) {
        this.transactionId1 = transactionId1;
    }

    public String getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public String getDetailRespCode() {
        return detailRespCode;
    }

    public void setDetailRespCode(String detailRespCode) {
        this.detailRespCode = detailRespCode;
    }

    public String getDetailRespDesc() {
        return detailRespDesc;
    }

    public void setDetailRespDesc(String detailRespDesc) {
        this.detailRespDesc = detailRespDesc;
    }

    public String getAdditionalInfo1() {
        return additionalInfo1;
    }

    public void setAdditionalInfo1(String additionalInfo1) {
        this.additionalInfo1 = additionalInfo1;
    }
}
