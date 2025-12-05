
package hn.com.tigo.invoice.dto;

public class CyclesDTO extends DTO{
    private long id;
    private String cycle;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCycle() {
        return cycle;
    }

    public void setCycle(String cycle) {
        this.cycle = cycle;
    }
}
