
package response.service.config.voucher.rfac.tigo.com.hn;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;
import request.service.config.voucher.rfac.tigo.com.hn.CaisDto;
import request.service.config.voucher.rfac.tigo.com.hn.Companies;
import request.service.config.voucher.rfac.tigo.com.hn.Copy;
import request.service.config.voucher.rfac.tigo.com.hn.DocCais;
import request.service.config.voucher.rfac.tigo.com.hn.DocCaisDet;
import request.service.config.voucher.rfac.tigo.com.hn.DocCaisDto;
import request.service.config.voucher.rfac.tigo.com.hn.DocCaisWithDetailsDto;
import request.service.config.voucher.rfac.tigo.com.hn.DocumentTypes;
import request.service.config.voucher.rfac.tigo.com.hn.ExchangeSettings;
import request.service.config.voucher.rfac.tigo.com.hn.Locations;
import request.service.config.voucher.rfac.tigo.com.hn.OnlineSettings;
import request.service.config.voucher.rfac.tigo.com.hn.Points;
import request.service.config.voucher.rfac.tigo.com.hn.Systems;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the response.service.config.voucher.rfac.tigo.com.hn package. 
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

    private final static QName _SaveRfacSettingsResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "saveRfacSettingsResponse");
    private final static QName _SaveDocCaisDetResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "saveDocCaisDetResponse");
    private final static QName _GetPointsResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getPointsResponse");
    private final static QName _GetDocCaisFindByCriteriaResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getDocCaisFindByCriteriaResponse");
    private final static QName _GetPointsFindBySelectionResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getPointsFindBySelectionResponse");
    private final static QName _DeleteDocCaisDetResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "deleteDocCaisDetResponse");
    private final static QName _GetDocumentTypesResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getDocumentTypesResponse");
    private final static QName _GetDocCaisFindByIddocResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getDocCaisFindByIddocResponse");
    private final static QName _SaveDocCaisResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "saveDocCaisResponse");
    private final static QName _GetCompaniesResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getCompaniesResponse");
    private final static QName _GetDocCaisDetFindByIddocResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getDocCaisDetFindByIddocResponse");
    private final static QName _GetPointsFindByIdpointResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getPointsFindByIdpointResponse");
    private final static QName _ApproveDocCaisResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "approveDocCaisResponse");
    private final static QName _GetLocationsResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getLocationsResponse");
    private final static QName _VerifDocCaisResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "verifDocCaisResponse");
    private final static QName _GetCaisFindByCriteriaResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getCaisFindByCriteriaResponse");
    private final static QName _CopyDocCaisResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "copyDocCaisResponse");
    private final static QName _GetRfacSettingsResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getRfacSettingsResponse");
    private final static QName _GetExchangeSettingsResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getExchangeSettingsResponse");
    private final static QName _GetSystemsResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "getSystemsResponse");
    private final static QName _SaveExchangeSettingsResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "saveExchangeSettingsResponse");
    private final static QName _DeleteDocCaisResponse_QNAME = new QName("http://hn.com.tigo.rfac.voucher.config.service.response/", "deleteDocCaisResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: response.service.config.voucher.rfac.tigo.com.hn
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "saveRfacSettingsResponse")
    public JAXBElement<Boolean> createSaveRfacSettingsResponse(Boolean value) {
        return new JAXBElement<Boolean>(_SaveRfacSettingsResponse_QNAME, Boolean.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DocCaisDet }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DocCaisDet }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "saveDocCaisDetResponse")
    public JAXBElement<DocCaisDet> createSaveDocCaisDetResponse(DocCaisDet value) {
        return new JAXBElement<DocCaisDet>(_SaveDocCaisDetResponse_QNAME, DocCaisDet.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Points }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Points }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getPointsResponse")
    public JAXBElement<Points> createGetPointsResponse(Points value) {
        return new JAXBElement<Points>(_GetPointsResponse_QNAME, Points.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DocCaisDto }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DocCaisDto }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getDocCaisFindByCriteriaResponse")
    public JAXBElement<DocCaisDto> createGetDocCaisFindByCriteriaResponse(DocCaisDto value) {
        return new JAXBElement<DocCaisDto>(_GetDocCaisFindByCriteriaResponse_QNAME, DocCaisDto.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Points }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Points }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getPointsFindBySelectionResponse")
    public JAXBElement<Points> createGetPointsFindBySelectionResponse(Points value) {
        return new JAXBElement<Points>(_GetPointsFindBySelectionResponse_QNAME, Points.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DocCaisDet }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DocCaisDet }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "deleteDocCaisDetResponse")
    public JAXBElement<DocCaisDet> createDeleteDocCaisDetResponse(DocCaisDet value) {
        return new JAXBElement<DocCaisDet>(_DeleteDocCaisDetResponse_QNAME, DocCaisDet.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DocumentTypes }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DocumentTypes }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getDocumentTypesResponse")
    public JAXBElement<DocumentTypes> createGetDocumentTypesResponse(DocumentTypes value) {
        return new JAXBElement<DocumentTypes>(_GetDocumentTypesResponse_QNAME, DocumentTypes.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DocCaisWithDetailsDto }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DocCaisWithDetailsDto }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getDocCaisFindByIddocResponse")
    public JAXBElement<DocCaisWithDetailsDto> createGetDocCaisFindByIddocResponse(DocCaisWithDetailsDto value) {
        return new JAXBElement<DocCaisWithDetailsDto>(_GetDocCaisFindByIddocResponse_QNAME, DocCaisWithDetailsDto.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DocCais }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DocCais }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "saveDocCaisResponse")
    public JAXBElement<DocCais> createSaveDocCaisResponse(DocCais value) {
        return new JAXBElement<DocCais>(_SaveDocCaisResponse_QNAME, DocCais.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Companies }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Companies }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getCompaniesResponse")
    public JAXBElement<Companies> createGetCompaniesResponse(Companies value) {
        return new JAXBElement<Companies>(_GetCompaniesResponse_QNAME, Companies.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DocCaisDet }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DocCaisDet }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getDocCaisDetFindByIddocResponse")
    public JAXBElement<DocCaisDet> createGetDocCaisDetFindByIddocResponse(DocCaisDet value) {
        return new JAXBElement<DocCaisDet>(_GetDocCaisDetFindByIddocResponse_QNAME, DocCaisDet.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Points }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Points }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getPointsFindByIdpointResponse")
    public JAXBElement<Points> createGetPointsFindByIdpointResponse(Points value) {
        return new JAXBElement<Points>(_GetPointsFindByIdpointResponse_QNAME, Points.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DocCais }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DocCais }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "approveDocCaisResponse")
    public JAXBElement<DocCais> createApproveDocCaisResponse(DocCais value) {
        return new JAXBElement<DocCais>(_ApproveDocCaisResponse_QNAME, DocCais.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Locations }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Locations }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getLocationsResponse")
    public JAXBElement<Locations> createGetLocationsResponse(Locations value) {
        return new JAXBElement<Locations>(_GetLocationsResponse_QNAME, Locations.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DocCais }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DocCais }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "verifDocCaisResponse")
    public JAXBElement<DocCais> createVerifDocCaisResponse(DocCais value) {
        return new JAXBElement<DocCais>(_VerifDocCaisResponse_QNAME, DocCais.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CaisDto }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CaisDto }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getCaisFindByCriteriaResponse")
    public JAXBElement<CaisDto> createGetCaisFindByCriteriaResponse(CaisDto value) {
        return new JAXBElement<CaisDto>(_GetCaisFindByCriteriaResponse_QNAME, CaisDto.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Copy }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Copy }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "copyDocCaisResponse")
    public JAXBElement<Copy> createCopyDocCaisResponse(Copy value) {
        return new JAXBElement<Copy>(_CopyDocCaisResponse_QNAME, Copy.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link OnlineSettings }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link OnlineSettings }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getRfacSettingsResponse")
    public JAXBElement<OnlineSettings> createGetRfacSettingsResponse(OnlineSettings value) {
        return new JAXBElement<OnlineSettings>(_GetRfacSettingsResponse_QNAME, OnlineSettings.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ExchangeSettings }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ExchangeSettings }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getExchangeSettingsResponse")
    public JAXBElement<ExchangeSettings> createGetExchangeSettingsResponse(ExchangeSettings value) {
        return new JAXBElement<ExchangeSettings>(_GetExchangeSettingsResponse_QNAME, ExchangeSettings.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Systems }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Systems }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "getSystemsResponse")
    public JAXBElement<Systems> createGetSystemsResponse(Systems value) {
        return new JAXBElement<Systems>(_GetSystemsResponse_QNAME, Systems.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "saveExchangeSettingsResponse")
    public JAXBElement<Boolean> createSaveExchangeSettingsResponse(Boolean value) {
        return new JAXBElement<Boolean>(_SaveExchangeSettingsResponse_QNAME, Boolean.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DocCais }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link DocCais }{@code >}
     */
    @XmlElementDecl(namespace = "http://hn.com.tigo.rfac.voucher.config.service.response/", name = "deleteDocCaisResponse")
    public JAXBElement<DocCais> createDeleteDocCaisResponse(DocCais value) {
        return new JAXBElement<DocCais>(_DeleteDocCaisResponse_QNAME, DocCais.class, null, value);
    }

}
