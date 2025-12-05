
package hn.com.tigo.invoice.dto;

import java.util.Date;

/**
 * Class NotesRequestDTO.
 * class that defines the NotesRequestDTO model to manipulate the entity to the database
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class NotesRequestDTO extends DTO {
    /** Attribute that determine id. */
    public long id; //DB: VARCHAR2
    
    /** Attribute that determine createDate. */
    public Date createDate; //DB: DATE
    
    /** Attribute that determine request. */
    public String request; //DB: VARCHAR2
    
    /** Attribute that determine base64Note. */
    public String base64Note; //DB: CLOB

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public String getRequest() {
        return request;
    }

    public void setRequest(String request) {
        this.request = request;
    }

    public String getBase64Note() {
        return base64Note;
    }

    public void setBase64Note(String base64Note) {
        this.base64Note = base64Note;
    }
}
