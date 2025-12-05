
package hn.com.tigo.da.responses;

import io.swagger.annotations.ApiModelProperty;

public class CardInfoResponse {
    @ApiModelProperty(value = "code", dataType = "String", allowableValues = "string values available", example = "0")
    private String code;
    @ApiModelProperty(value = "description", dataType = "String", allowableValues = "string values available", example = "Success")
    private String description;
    private CardInfoByClientResponse cardInfo;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CardInfoByClientResponse getCardInfo() {
        return cardInfo;
    }

    public void setCardInfo(CardInfoByClientResponse cardInfo) {
        this.cardInfo = cardInfo;
    }
}
