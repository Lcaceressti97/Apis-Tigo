/*
 * SingletonInvoiceLocal interface that configure the cache
 */
package hn.com.tigo.notes.utils;

import java.util.HashMap;
import javax.ejb.Local;

@Local
public interface SingletonInvoiceLocal {
    public void setParamsDb();
    public HashMap<String, String> getParams();
}
