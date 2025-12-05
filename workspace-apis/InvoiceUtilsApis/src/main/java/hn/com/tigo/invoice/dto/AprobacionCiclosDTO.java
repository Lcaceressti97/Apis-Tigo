
package hn.com.tigo.invoice.dto;

/**
 *
 * @author KerimFortin
 */
public class AprobacionCiclosDTO extends DTO{
    private String uuid;
    private long idProcess;
    private int cycleType;
    private String userRequest;
    private String dateRequestString;
    private String commentRequest;
    private String userApprove;
    private String dateApproveString;
    private String commentApprove;
    private int status;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public long getIdProcess() {
        return idProcess;
    }

    public void setIdProcess(long idProcess) {
        this.idProcess = idProcess;
    }

    public int getCycleType() {
        return cycleType;
    }

    public void setCycleType(int cycleType) {
        this.cycleType = cycleType;
    }

    public String getUserRequest() {
        return userRequest;
    }

    public void setUserRequest(String userRequest) {
        this.userRequest = userRequest;
    }

    public String getDateRequestString() {
        return dateRequestString;
    }

    public void setDateRequestString(String dateRequestString) {
        this.dateRequestString = dateRequestString;
    }

    public String getCommentRequest() {
        return commentRequest;
    }

    public void setCommentRequest(String commentRequest) {
        this.commentRequest = commentRequest;
    }

    public String getUserApprove() {
        return userApprove;
    }

    public void setUserApprove(String userApprove) {
        this.userApprove = userApprove;
    }

    public String getDateApproveString() {
        return dateApproveString;
    }

    public void setDateApproveString(String dateApproveString) {
        this.dateApproveString = dateApproveString;
    }

    public String getCommentApprove() {
        return commentApprove;
    }

    public void setCommentApprove(String commentApprove) {
        this.commentApprove = commentApprove;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
