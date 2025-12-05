package hn.com.tigo.invoice.dto;

public class SimpleOrderRequest {

    private int channelId;
    private String subscriberId;
    private long productId;
    private int quantity;
    private String externalTransacionId;
    private String comment;
    private AdditionalParameters additionalParameters;

    public int getChannelId() {
        return channelId;
    }

    public void setChannelId(int channelId) {
        this.channelId = channelId;
    }

    public String getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public long getProductId() {
        return productId;
    }

    public void setProductId(long productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getExternalTransacionId() {
        return externalTransacionId;
    }

    public void setExternalTransacionId(String externalTransacionId) {
        this.externalTransacionId = externalTransacionId;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public AdditionalParameters getAdditionalParameters() {
        return additionalParameters;
    }

    public void setAdditionalParameters(AdditionalParameters additionalParameters) {
        this.additionalParameters = additionalParameters;
    }

    
}
