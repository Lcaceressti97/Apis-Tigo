package hn.com.tigo.invoice.dto;

import java.util.List;

/**
 * Class NotifyModel.
 * class that defines the NotifyModel model to manipulate the entity to the database
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
public class NotifyModel {
    /** Attribute that determine uuids. */
    List<UUIDModel> uuids;

    public List<UUIDModel> getUuids() {
        return uuids;
    }

    public void setUuids(List<UUIDModel> uuids) {
        this.uuids = uuids;
    }
    
}
