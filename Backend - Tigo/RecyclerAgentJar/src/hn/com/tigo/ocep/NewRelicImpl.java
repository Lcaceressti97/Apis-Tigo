package hn.com.tigo.ocep;

import com.newrelic.api.agent.NewRelic;


/**
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 7/22/2021
 * 
 */
public class NewRelicImpl {

	/**
	 * The method register metric in newrelic
	 * @param appId
	 * @param time
	 */
    public static void addNewRelicMetric(String appId, float time) {
        try {
        	NewRelic.recordMetric(appId, time);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    
    /**
     * The method register errors in metric the new relic
     * @param message
     */
    public static void addNewRelicError(Throwable message) {
        try {
			NewRelic.noticeError(message);
        } catch (Exception ex) {
        	ex.printStackTrace();
        }
    }
    
    /**
     * The method register errors in metric the new relic
     * @param message
     */
    public static void addNewRelicErrorMessage(String message) {
        try {
			NewRelic.noticeError(message);
        } catch (Exception ex) {
        	ex.printStackTrace();
        }
    }

}