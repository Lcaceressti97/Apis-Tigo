
package hn.com.tigo.securitycpe.dto;

public class RequestEncriptDecriptModel extends DTO{
    private String adapter;    
    private String text; 
    private String token; 

    public String getAdapter() {
        return adapter;
    }

    public void setAdapter(String adapter) {
        this.adapter = adapter;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
    
    
}
