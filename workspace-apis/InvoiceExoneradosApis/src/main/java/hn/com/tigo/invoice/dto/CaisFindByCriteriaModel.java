
package hn.com.tigo.invoice.dto;

public class CaisFindByCriteriaModel {
    private long idsystem;
    private long idpoint;
    private long documenttype;
    private String deleted;
    private long first;
    private long pageSize;
    private String usert;
    private String terminal;

    public long getIdsystem() {
        return idsystem;
    }

    public void setIdsystem(long idsystem) {
        this.idsystem = idsystem;
    }

    public long getIdpoint() {
        return idpoint;
    }

    public void setIdpoint(long idpoint) {
        this.idpoint = idpoint;
    }

    public long getDocumenttype() {
        return documenttype;
    }

    public void setDocumenttype(long documenttype) {
        this.documenttype = documenttype;
    }

    public String getDeleted() {
        return deleted;
    }

    public void setDeleted(String deleted) {
        this.deleted = deleted;
    }

    public long getFirst() {
        return first;
    }

    public void setFirst(long first) {
        this.first = first;
    }

    public long getPageSize() {
        return pageSize;
    }

    public void setPageSize(long pageSize) {
        this.pageSize = pageSize;
    }

    public String getUsert() {
        return usert;
    }

    public void setUsert(String usert) {
        this.usert = usert;
    }

    public String getTerminal() {
        return terminal;
    }

    public void setTerminal(String terminal) {
        this.terminal = terminal;
    }
}
