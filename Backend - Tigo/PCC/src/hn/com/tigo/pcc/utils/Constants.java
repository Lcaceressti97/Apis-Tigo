
package hn.com.tigo.pcc.utils;

public class Constants {
    private static PropertiesLoader properties = PropertiesLoader.getInstance();
    public static final String URLCOLAS = properties.getProperty("general.url.colas");
    public static final String CONNECTIONFACTORY = properties.getProperty("general.connection.factory");
    public static final String QUEUENAME = properties.getProperty("general.queue.name");
    public static final String EXECUTE_ORDER_SERVICE = properties.getProperty("executeOrder.ws.url");
}
