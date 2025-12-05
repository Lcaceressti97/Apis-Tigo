
package hn.com.tigo.invoice.dto;

/**
 *
 * @author Maria Fernanda
 */
public class ReProcessDTO extends DTO{
    private long id;
    private int typeProcess;
    private String user;
    private String comment;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getTypeProcess() {
        return typeProcess;
    }

    public void setTypeProcess(int typeProcess) {
        this.typeProcess = typeProcess;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
    
}
