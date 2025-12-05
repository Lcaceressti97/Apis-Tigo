
package com.huawei.cbs.dc.wsservice.bmpinterface;

import javax.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.huawei.cbs.dc.wsservice.bmpinterface package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {


    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.huawei.cbs.dc.wsservice.bmpinterface
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CreatePARequest }
     * 
     */
    public CreatePARequest createCreatePARequest() {
        return new CreatePARequest();
    }

    /**
     * Create an instance of {@link CreatePAResultMsg }
     * 
     */
    public CreatePAResultMsg createCreatePAResultMsg() {
        return new CreatePAResultMsg();
    }

    /**
     * Create an instance of {@link CreatePAResult }
     * 
     */
    public CreatePAResult createCreatePAResult() {
        return new CreatePAResult();
    }

    /**
     * Create an instance of {@link CreatePARequestMsg }
     * 
     */
    public CreatePARequestMsg createCreatePARequestMsg() {
        return new CreatePARequestMsg();
    }

    /**
     * Create an instance of {@link AcctAccessCode }
     * 
     */
    public AcctAccessCode createAcctAccessCode() {
        return new AcctAccessCode();
    }

    /**
     * Create an instance of {@link PADetailInfo }
     * 
     */
    public PADetailInfo createPADetailInfo() {
        return new PADetailInfo();
    }

    /**
     * Create an instance of {@link CreatePARequest.PAInvoiceInfo }
     * 
     */
    public CreatePARequest.PAInvoiceInfo createCreatePARequestPAInvoiceInfo() {
        return new CreatePARequest.PAInvoiceInfo();
    }

}
