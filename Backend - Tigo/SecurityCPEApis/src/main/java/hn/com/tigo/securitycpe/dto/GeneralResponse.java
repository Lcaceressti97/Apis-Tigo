package hn.com.tigo.securitycpe.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Class GeneralResponse.
 *
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class GeneralResponse {

    private String code;
    private String description;
    private SecurityAdaptersDTO response;
    private String keyEncrypt; 
    private String keyDecrypt;
    private String token;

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

    public SecurityAdaptersDTO getResponse() {
        return response;
    }

    public void setResponse(SecurityAdaptersDTO response) {
        this.response = response;
    }

    public String getTxtEncrypt() {
        return keyEncrypt;
    }

    public void setTxtEncrypt(String keyEncrypt) {
        this.keyEncrypt = keyEncrypt;
    }

    public String getTxtDecrypt() {
        return keyDecrypt;
    }

    public void setTxtDecrypt(String keyDecrypt) {
        this.keyDecrypt = keyDecrypt;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
    
    
}
