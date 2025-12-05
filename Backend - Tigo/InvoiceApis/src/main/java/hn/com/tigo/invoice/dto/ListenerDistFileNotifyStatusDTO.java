package hn.com.tigo.invoice.dto;

/**
 * ListenerDistFileModel. class that defines the parameters of the
 * LIST_DIST_FILE table for update Notify_Status
 *
 * @author Leonardo Vijil <mailto:lvijil@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 11-20-2019 10:16:06 AM 2019
 */
public class ListenerDistFileNotifyStatusDTO extends DTO {

    /**
     * Attribute that determine id.
     */
    private long id; // DB: NUMBER

    /**
     * Attribute that determine idProcessFile.
     */
    private long idProcessFile; // DB: NUMBER

    /**
     * Attribute that determine notifyStatus.
     */
    private long notifyStatus; // DB: NUMBER

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getIdProcessFile() {
        return idProcessFile;
    }

    public void setIdProcessFile(long idProcessFile) {
        this.idProcessFile = idProcessFile;
    }

    public long getNotifyStatus() {
        return notifyStatus;
    }

    public void setNotifyStatus(long notifyStatus) {
        this.notifyStatus = notifyStatus;
    }

}
